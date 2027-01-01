package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A160478 The p(n) sequence that is associated with the Zeta triangle A160474.
 * @author Gregory Morse
 */
public class A160478 extends Sequence2 {

  private final A160476 mColumn = new A160476();
  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    return mColumn.next().multiply(3).multiply(Functions.FACTORIAL.z(2 * mN - 1)).shiftRight(2 * mN - 3);
  }
}
