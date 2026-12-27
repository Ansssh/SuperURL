import { useState, type FormEvent } from "react";
import Footer from "./components/Footer";
import Header from "./components/Header";

interface LongURLProps {
  className?: string;
}

function LongURL({ className = "w-[0.9em] h-[0.9em] shrink-0" }: LongURLProps) {
  return (
    <svg
      viewBox="0 0 16 16"
      fill="none"
      xmlns="http://www.w3.org/2000/svg"
      className={className}
      aria-hidden="true"
    >
      <path d="M16 1L15 0L0 6V8L7 9L8 16H10L16 1Z" fill="currentColor" />
    </svg>
  );
}

function App() {
  const [longUrl, setLongUrl] = useState("");
  const [alias, setAlias] = useState("");

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    // Wire up your API / state handler here
  };

  return (
    <div className="flex min-h-screen flex-col justify-between bg-white text-neutral-900">
      <Header />

      <main className="flex flex-1 items-center px-4 py-8 sm:px-6 lg:px-8">
        <section className="mx-auto grid w-full max-w-5xl grid-cols-1 gap-8 p-6 sm:p-8 lg:grid-cols-2 lg:items-center lg:gap-12 lg:p-12">
          {/* Left column: headline */}
          <div className="space-y-2">
            <h1 className="text-3xl font-light tracking-tight sm:text-4xl lg:leading-tight">
              Shorten links.
              <br />
              Track clicks.
              <br />
              Keep it clean.
            </h1>
          </div>

          {/* Right column: form */}
          <form onSubmit={handleSubmit} className="w-full space-y-5">
            <div className="space-y-1.5">
              <label
                htmlFor="long-url"
                className="flex items-center gap-1.5 text-sm font-medium sm:text-base"
              >
                <LongURL />
                <span>
                  Long URL <span className="text-red-500">*</span>
                </span>
              </label>
              <input
                id="long-url"
                type="url"
                value={longUrl}
                onChange={(e) => setLongUrl(e.target.value)}
                placeholder="https://example.com/your-very-long-url-goes-here..."
                required
                className="w-full rounded border border-neutral-300 bg-gray-100 px-3 py-2.5 text-sm outline-none transition focus:border-neutral-900 focus:bg-white"
              />
            </div>

            <div className="space-y-1.5">
              <label
                htmlFor="alias"
                className="block text-sm font-medium sm:text-base"
              >
                Alias <span className="text-xs text-neutral-500">(optional)</span>
              </label>

              <div className="flex flex-col gap-2.5 sm:flex-row sm:items-stretch">
                <div className="flex min-w-0 flex-1 items-center rounded border border-neutral-300 bg-gray-100 focus-within:border-neutral-900 focus-within:bg-white">
                  <span className="shrink-0 pl-3 text-sm text-neutral-500 select-none">
                    sho.rt/
                  </span>
                  <input
                    id="alias"
                    type="text"
                    value={alias}
                    onChange={(e) => setAlias(e.target.value)}
                    placeholder="my-custom-slug"
                    pattern="[A-Za-z0-9_-]+"
                    className="min-w-0 flex-1 bg-transparent px-2 py-2.5 text-sm outline-none"
                  />
                </div>

                <button
                  type="submit"
                  className="shrink-0 rounded bg-neutral-900 px-5 py-2.5 text-sm font-medium text-white transition hover:bg-neutral-800 active:scale-[0.99]"
                >
                  Submit
                </button>
              </div>
            </div>
          </form>
        </section>
      </main>

      <Footer />
    </div>
  );
}

export default App;