package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.SolidTableauHook;

/**
 * A258586 Number of solid standard Young tableaux of shape [[{n}^(n+1)],[n]^n].
 * @author Gregory Morse
 */
public class A258586 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return SolidTableauHook.count(mN, mN, mN);
  }
}
