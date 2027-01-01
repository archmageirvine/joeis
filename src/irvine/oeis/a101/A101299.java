package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A101299 Numbers n such that -1 + Sum_{x=1..n} phi(x) is a prime number.
 * @author Gregory Morse
 */
public class A101299 extends Sequence1 {

  private Z mSum = Z.NEG_ONE;
  private long mN = 0;

  @Override
  public Z next() {
    do {
      mSum = mSum.add(Functions.PHI.z(++mN));
    } while (!mSum.isProbablePrime());
    return Z.valueOf(mN);
  }
}
