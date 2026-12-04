package irvine.oeis;

import java.lang.reflect.InvocationTargetException;
import java.util.function.Supplier;

import irvine.math.graph.Graph;
import irvine.math.nauty.Counter;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.nauty.GraphProcessor;
import irvine.math.z.Z;

/**
 * A sequence generated using nauty (potentially) running in parallel.
 * Uses the <code>res/mod</code> feature of nauty to execute nauty
 * in parallel.
 * @author Sean A. Irvine
 */
public abstract class ParallelGenerateGraphsSequence extends AbstractSequence implements DirectSequence {

  protected static final int THREADS = Integer.parseInt(System.getProperty("oeis.threads",
    String.valueOf(Runtime.getRuntime().availableProcessors())));

  protected int mN;
  private final int mFirstNonZero;
  private final int mFlags;
  private final Supplier<Counter> mCounterFactory;

  /**
   * Construct a new parallel execution of nauty.
   * @param offset first index
   * @param start one less than the first term (number of vertices)
   * @param firstNonZero first nonzero term
   * @param flags flags controlling the kinds of graph to generate
   * @param counterFactory per thread counter factory (this form is useful when the <code>getCount</code> method is complicated)
   */
  protected ParallelGenerateGraphsSequence(final int offset, final int start, final int firstNonZero, final int flags, final Supplier<Counter> counterFactory) {
    super(offset);
    mN = start;
    mFirstNonZero = firstNonZero;
    mFlags = flags;
    mCounterFactory = counterFactory;
  }

  /**
   * Construct a new parallel execution of nauty.
   * @param start one less than the first term (number of vertices)
   * @param firstNonZero first nonzero term
   * @param flags flags controlling the kinds of graph to generate
   * @param counterFactory per thread counter factory
   */
  protected ParallelGenerateGraphsSequence(final int start, final int firstNonZero, final int flags, final Supplier<Counter> counterFactory) {
    this(start + 1, start, firstNonZero, flags, counterFactory);
  }

  /**
   * Set up the required parameters for graphs to be generated.
   * @param gg partially initialized generator
   */
  protected abstract void graphGenInit(final GenerateGraphs gg);

  private final class MyThread extends Thread implements GraphProcessor {

    private final int mResidue;
    private final Counter mCounter;
    private long mCount = 0;

    private MyThread(final int residue, final Counter counter) {
      mResidue = residue;
      mCounter = counter;
    }

    private GenerateGraphs mGenerator;

    @Override
    public void process(final Graph graph) {
      if (isCancelled()) {
        mGenerator.stop();
        return;
      }
      mCount += mCounter.getCount(graph);
      if (isCancelled()) {
        mGenerator.stop();
      }
    }

    @Override
    public void run() {
      mGenerator = new GenerateGraphs(THREADS);
      mGenerator.setProcessor(this);
      ParallelGenerateGraphsSequence.this.graphGenInit(mGenerator);
      mGenerator.sanitizeParams();
      mGenerator.run(mFlags, 0, mResidue);
    }
  }

  protected void init(final int n) {
  }

  @Override
  public Z a(final long n) {
    if (n < mFirstNonZero) {
      return Z.ZERO;
    }
    mN = (int) n;
    init(mN);
    final MyThread[] jobs = new MyThread[THREADS];
    for (int k = 0; k < jobs.length; ++k) {
      jobs[k] = new MyThread(k, mCounterFactory.get());
      jobs[k].start();
    }
    Z sum = Z.ZERO;
    for (final MyThread job : jobs) {
      try {
        job.join();
        sum = sum.add(job.mCount);
      } catch (final InterruptedException e) {
        throw new RuntimeException(e);
      }
    }
    return sum;
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }

  protected boolean isCancelled() {
    return false;
  }

  /**
   * Run a particular value of a subclass of this sequence.
   * @param args n
   */
  public static void main(final String... args) {
    final int n = Integer.parseInt(args[0]);
    // Determine the name of the class that invoked the main method
    final String command = System.getProperty("sun.java.command");
    final String subclassName = command.substring(0, command.indexOf(' '));
    try {
      final Class<?> clazz = Class.forName(subclassName);
      if (DirectSequence.class.isAssignableFrom(clazz)) {
        // Instantiate the subclass using the no-arg constructor
        final DirectSequence sequenceInstance = (DirectSequence) clazz.getDeclaredConstructor().newInstance();
        System.out.println(sequenceInstance.a(n));
      } else {
        throw new RuntimeException(); // should not happen
      }
    } catch (final ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
      throw new RuntimeException(e);
    }
  }
}

