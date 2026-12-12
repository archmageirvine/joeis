package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Coefficients of B(x) = x + x times the fixed self-iterate of B(x).
 * @author Gregory Morse
 */
public class SeriesIterationRoot extends MemorySequence {

  private final int mOrder;
  private final SeriesIterationArray mIterates;

  /**
   * Construct the positive-degree coefficients of the zero-constant solution.
   * @param order number of self-compositions
   */
  public SeriesIterationRoot(final int order) {
    super(1);
    mOrder = order;
    mIterates = new SeriesIterationArray(new PrependSequence(new LambdaSequence(1, n -> a(n)), 0));
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    // The x multiplier makes this a recurrence in earlier degrees.
    return n == 1 ? Z.ONE : mIterates.matrixElement(n - 1, mOrder);
  }
}
