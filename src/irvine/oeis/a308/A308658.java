package irvine.oeis.a308;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001597;
import irvine.oeis.triangle.AntidiagonalSequence;
import java.util.ArrayList;
import java.util.List;

/**
 * A308658 Square array read by downward antidiagonals: A(n, k) is the number of primes between the n-th and (n+k)-th perfect powers with exponent &gt; 1, k &gt; 0.
 * @author Gregory Morse
 */
public class A308658 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A308658() {
    super(1, new MemoryFunctionInt2<>() {
      private final List<Z> mCounts = new ArrayList<>();
      private final A001597 mPowers = new A001597();

      @Override
      protected Z compute(final int n, final int k) {
        while (mCounts.size() < n + k) {
          mCounts.add(Functions.PRIME_PI.z(mPowers.next()));
        }
        return mCounts.get(n + k - 1).subtract(mCounts.get(n - 1));
      }
    });
  }
}
