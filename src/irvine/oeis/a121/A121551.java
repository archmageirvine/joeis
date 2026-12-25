package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.partition.IncreasingPartCompositions;

/**
 * A121551 Number of parts in all the compositions of n into Fibonacci numbers (i.e., in all ordered sequences of Fibonacci numbers having sum n; only one 1 is considered as a Fibonacci number).
 * @author Gregory Morse
 */
public class A121551 extends MemorySequence {
  private final IncreasingPartCompositions mCounts = new IncreasingPartCompositions(
    new LambdaSequence(2, n -> Functions.FIBONACCI.z(n)));

  /** Construct the sequence. */
  public A121551() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    Z sum = Z.ZERO;
    for (int k = 2; ; ++k) {
      final Z p = Functions.FIBONACCI.z(k);
      if (p.compareTo(n) > 0) {
        return sum;
      }
      final int remaining = n - p.intValueExact();
      sum = sum.add(mCounts.a(remaining));
      if (remaining > 0) {
        sum = sum.add(a(remaining));
      }
    }
  }
}
