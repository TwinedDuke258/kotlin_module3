package com.example.kotlin_module3

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.kotlin_module3.ui.theme.KotlinModule3Theme
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.width

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate вызван")
        setContent {
            KotlinModule3Theme {
                AllTasksApp()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart вызван")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume вызван")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause вызван")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop вызван")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy вызван")
    }

    companion object {
        const val TAG = "MainActivityLifecycle"
    }
}

// ==================== ГЛАВНЫЙ ПЕРЕКЛЮЧАТЕЛЬ

@Composable
fun AllTasksApp() {
    var selectedTask by remember { mutableIntStateOf(1) }
    val tasks = listOf(1, 2, 3, 4, 5, 6, 7, 8)

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEEEEEE))
                .padding(top = 40.dp, bottom = 8.dp, start = 8.dp, end = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                tasks.forEach { taskNumber ->
                    Button(
                        onClick = { selectedTask = taskNumber },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedTask == taskNumber) Color(0xFF1D4E6B) else Color.Gray
                        )
                    ) {
                        Text("№$taskNumber", color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
        HorizontalDivider()
        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTask) {
                1 -> Task1Screen()
                2 -> Task2Screen()
                3 -> Task3Screen()
                4 -> Task4Screen()
                5 -> Task5Screen()
                6 -> Task6Screen()
                7 -> Task7TodoNav()
                8 -> Task8InfoScreen()
            }
        }
    }
}

// ==================== ЗАДАНИЕ 1

data class CourseCardItem(
    val id: Int,
    val title: String,
    val description: String,
    val imageColor: Color
)

@Composable
fun Task1Screen() {
    val items = remember {
        (1..10).map {
            CourseCardItem(
                id = it,
                title = "Элемент списка №$it",
                description = "Описание карточки №$it в Jetpack Compose",
                imageColor = Color(0xFF1D4E6B)
            )
        }
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items, key = { it.id }) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8E8EE)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Image(
                        painter = ColorPainter(item.imageColor),
                        contentDescription = "Изображение карточки",
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                    )
                    Column {
                        Text(
                            text = item.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = item.description,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

// ==================== ЗАДАНИЕ 2

@Composable
fun Task2Screen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Задание 2: Настройка темы", style = MaterialTheme.typography.titleLarge)
        Text("Шрифт Montserrat Regular — bodyLarge", style = MaterialTheme.typography.bodyLarge)
        Text("Шрифт Montserrat Bold — labelLarge", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        Card(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Форма medium (16.dp)", color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Форма large (24.dp)", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}

// ==================== ЗАДАНИЕ 3

@Composable
fun Task3Screen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Задание 3: Логирование жизненного цикла", style = MaterialTheme.typography.titleLarge)
        Text("Logcat с фильтром по тегу 'MainActivityLifecycle'.")
    }
}

// ==================== ЗАДАНИЕ 4

class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value = _count.value + 1
    }
}

@Composable
fun Task4Screen(viewModel: CounterViewModel = viewModel()) {
    val count by viewModel.count.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Счётчик: $count", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.increment() }) {
            Text("Увеличить (+1)")
        }
    }
}

// ==================== ЗАДАНИЕ 5

@Composable
fun Task5Screen() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Home") {
        composable("Home") {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Главный экран (Home)", fontSize = 24.sp)
                Spacer(Modifier.height(16.dp))
                Button(onClick = { navController.navigate("Details") }) {
                    Text("Перейти на Details")
                }
            }
        }
        composable("Details") {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Экран деталей (Details)", fontSize = 24.sp)
                Spacer(Modifier.height(8.dp))
                Text("Подробная информация успешно открыта через NavHost.")
                Spacer(Modifier.height(16.dp))
                Button(onClick = { navController.popBackStack() }) {
                    Text("Назад")
                }
            }
        }
    }
}

// ==================== ЗАДАНИЕ 6

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun Task6Screen() {
    val windowSizeClass = calculateWindowSizeClass(LocalContext.current as ComponentActivity)
    Task6AdaptiveScreen(windowSizeClass.widthSizeClass)
}

@Composable
fun Task6AdaptiveScreen(windowSize: WindowWidthSizeClass) {
    val sections = listOf("Архитектура MVVM", "Jetpack Compose", "Kotlin Coroutines", "Navigation")
    var selected by remember { mutableStateOf(sections.first()) }

    if (windowSize == WindowWidthSizeClass.Compact) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Компактный режим (1 колонка)", fontWeight = FontWeight.Bold)
            sections.forEach { section ->
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { selected = section },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(section, modifier = Modifier.padding(16.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("Выбрано: $selected")
        }
    } else {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                sections.forEach { section ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selected = section },
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(section, modifier = Modifier.padding(16.dp))
                    }
                }
            }
            Card(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Детали раздела (2 колонки):", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Выбрана тема: $selected")
                }
            }
        }
    }
}

// ==================== ЗАДАНИЕ 7

data class TodoItem(val id: Int, val title: String, val description: String, val isCompleted: Boolean)
data class TodoItemDto(val id: Int, val title: String, val description: String, val isCompleted: Boolean)

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()
    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return gson.fromJson(json, type)
    }
}

class TodoRepositoryImpl(private val dataSource: TodoJsonDataSource) : TodoRepository {
    private val todos = mutableListOf<TodoItem>()
    private var loaded = false

    private fun ensureLoaded() {
        if (!loaded) {
            todos.clear()
            todos.addAll(dataSource.getTodos().map {
                TodoItem(it.id, it.title, it.description, it.isCompleted)
            })
            loaded = true
        }
    }

    override suspend fun getTodos(): List<TodoItem> {
        ensureLoaded()
        return todos.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        ensureLoaded()
        val index = todos.indexOfFirst { it.id == id }
        if (index >= 0) {
            val item = todos[index]
            todos[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {
    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos: StateFlow<List<TodoItem>> = _todos.asStateFlow()

    private val getTodosUseCase = GetTodosUseCase(repository)
    private val toggleTodoUseCase = ToggleTodoUseCase(repository)

    init {
        loadTodos()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            _todos.value = getTodosUseCase()
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            _todos.value = getTodosUseCase()
        }
    }
}

@Composable
fun Task7TodoNav() {
    val context = LocalContext.current
    val repo = remember { TodoRepositoryImpl(TodoJsonDataSource(context)) }
    val viewModel: TodoViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(repo) as T
        }
    })
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TodoListScreen(viewModel) { id ->
                navController.navigate("detail/$id")
            }
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            TodoDetailScreen(viewModel, id) {
                navController.popBackStack()
            }
        }
    }
}

@Composable
fun TodoListScreen(viewModel: TodoViewModel, onItemClick: (Int) -> Unit) {
    val todos by viewModel.todos.collectAsState()
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(todos, key = { it.id }) { todo ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onItemClick(todo.id) },
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.isCompleted,
                        onCheckedChange = { viewModel.toggle(todo.id) }
                    )
                    Column(modifier = Modifier.padding(start = 8.dp)) {
                        Text(todo.title, fontWeight = FontWeight.Bold)
                        Text(todo.description, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun TodoDetailScreen(viewModel: TodoViewModel, id: Int, onBack: () -> Unit) {
    val todos by viewModel.todos.collectAsState()
    val todo = todos.firstOrNull { it.id == id }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            Spacer(Modifier.width(4.dp))
            Text("Назад", fontWeight = FontWeight.Bold)
        }
        if (todo != null) {
            Text(todo.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(todo.description, fontSize = 16.sp)
            Text(if (todo.isCompleted) "Выполнено" else "Не выполнено", fontSize = 16.sp)
        } else {
            Text("Задача не найдена")
        }
    }
}

// ==================== ЗАДАНИЕ 8

@Composable
fun Task8InfoScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Задание 8: Тесты", style = MaterialTheme.typography.titleLarge)
        Text("Unit-тесты: TodoUseCaseTest (test/) — GetTodosUseCase возвращает 3 задачи; ToggleTodoUseCase меняет isCompleted.")
        Text("UI-тесты: TodoUiTest (androidTest/) — отображаются 3 задачи; чекбокс переключает статус; навигация List → Detail → List.")
    }
}