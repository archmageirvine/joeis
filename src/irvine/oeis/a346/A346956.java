package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a187.A187680;

/**
 * A346956 Numbers k such that A000203(k) and A007955(k) are both divisible by A187680(k).
 * @author Gregory Morse
 */
public class A346956 extends Sequence1 {

  private final A187680 mResidue = new A187680();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z r = mResidue.next();
      ++mN;
      // If the residue divides the divisor sum, it divides the divisor product too.
      if (!r.isZero() && Functions.SIGMA1.z(mN).mod(r).isZero()) {
        return Z.valueOf(mN);
      }
    }
  }
}
