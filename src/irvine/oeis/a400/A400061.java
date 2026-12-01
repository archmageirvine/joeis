package irvine.oeis.a400;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a020.A020914;
import irvine.oeis.a100.A100982;

/**
 * A400061 allocated for Ruud H.G. van Tol.
 * @author Sean A. Irvine
 */
public class A400061 extends Sequence1 {

  private final Sequence mA = new A020914().skip();
  private final Sequence mB = new A100982();
  private long mN = 0;

  @Override
  public Z next() {
    final Z t = mA.next();
    return Binomial.binomial(t, ++mN).subtract(t.multiply(mB.next()));
  }
}
