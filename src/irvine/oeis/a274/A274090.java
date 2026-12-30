package irvine.oeis.a274;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274090 a(n) = nearest integer to n^2 * cos(sqrt(n)).
 * @author Gregory Morse
 */
public class A274090 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    return CR.valueOf(++mN).sqrt().cos().multiply(Z.valueOf(mN).square()).round();
  }
}
