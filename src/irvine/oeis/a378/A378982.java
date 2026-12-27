package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;

/**
 * A378982 a(n) = (A003961(n)-(1+sigma(n))) mod (A003961(n)-2*n), where A003961 is fully multiplicative with a(prime(i)) = prime(i+1).
 * @author Gregory Morse
 */
public class A378982 extends Sequence1 {

  private final A003961 mShift = new A003961();
  private long mN = 0;

  @Override
  public Z next() {
    final Z t = mShift.next();
    return t.subtract(Functions.SIGMA1.z(++mN)).subtract(1).mod(t.subtract(Z.valueOf(mN).multiply2()).abs());
  }
}
