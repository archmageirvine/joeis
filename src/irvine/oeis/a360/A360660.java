package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a116.A116539;

/**
 * A360660 Number of inequivalent n X n {0,1} matrices modulo permutation of the rows, with exactly n 1's.
 * @author Gregory Morse
 */
public class A360660 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return A116539.rows(mN, false).skip(mN).next();
  }
}
