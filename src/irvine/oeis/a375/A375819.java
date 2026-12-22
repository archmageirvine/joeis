package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000217;

/**
 * A375819 Numbers k such that the sum of the numbers from 1 to k and that from 1 to k+1 share the same sum of divisors.
 * @author Gregory Morse
 */
public class A375819 extends Sequence1 {

  private final A000217 mTriangular = new A000217();
  private Z mPrevious = Functions.SIGMA1.z(mTriangular.skip(1).next());
  private long mN;

  @Override
  public Z next() {
    while (true) {
      final Z value = Functions.SIGMA1.z(mTriangular.next());
      ++mN;
      final boolean same = value.equals(mPrevious);
      mPrevious = value;
      if (same) {
        return Z.valueOf(mN);
      }
    }
  }

  /** Construct the sequence. */
  public A375819() {
    super();
  }
}
