# टैबलेट से APK बनाने की गाइड (GitHub Actions)

इस तरीके में APK GitHub के cloud runner पर build होगा; Samsung टैबलेट पर Android Studio/SDK इंस्टॉल करने की जरूरत नहीं।

## पहले जरूरी बातें
- Chrome में github.com खोलें और अपना GitHub account बनाएं/sign in करें।
- ZIP को Extract करें। अगर टैबलेट में extract सुविधा नहीं है, Files app या किसी भरोसेमंद archive app का उपयोग करें।
- Extract किए गए `ShikantOptical` folder की अंदर की सभी files और folders GitHub repository में upload करें। ZIP file को अकेले upload न करें।
- `.github/workflows/android.yml` सहित hidden `.github` folder मौजूद होना चाहिए।

## GitHub पर repository बनाना
1. GitHub में `+` > `New repository` चुनें।
2. Repository name `shikant-optical-app` रखें। Private चुनना बेहतर है क्योंकि आगे customer-data संबंधित source हो सकता है।
3. Create repository करें।
4. `Add file` > `Upload files` चुनें।
5. Extracted project की सभी files/folders upload करें; `.github/workflows/android.yml` path सुरक्षित रहना चाहिए।
6. Commit changes करें।

## APK build करना
1. Repository में `Actions` tab खोलें।
2. `Build Android APK` workflow चुनें।
3. `Run workflow` दबाएं (या push के बाद अपने-आप शुरू होने दें)।
4. Build सफल होने पर workflow run के नीचे `Artifacts` में `shikant-optical-debug-apk` डाउनलोड करें।
5. ZIP artifact extract करें; उसमें `app-debug.apk` होगा।
6. APK टैबलेट पर खोलें। Android पूछे तो केवल GitHub से डाउनलोड की गई अपनी build के लिए browser/files app को install permission दें। Install करने के बाद वह permission बंद कर दें।

## सीमाएं और सुरक्षा
- यह debug APK है, Play Store/release signing वाला APK नहीं।
- इस समय source केवल Phase 1 UI shell है। Dashboard numbers placeholders हैं; customer, prescription, billing, reminder, inventory, reports, backup database features अभी बने नहीं हैं।
- इस source project को अभी इस environment में compile/device-test नहीं किया गया है। GitHub Actions build सफल होना compile की जांच है; वास्तविक टैबलेट पर UI और व्यवहार अलग से टेस्ट करना होगा।
- वास्तविक ग्राहक डेटा तब तक न डालें जब तक Room database, backup/restore और सुरक्षा परीक्षण पूरे न हों।
- GitHub repository private रखें; APK और source को सार्वजनिक न करें।
