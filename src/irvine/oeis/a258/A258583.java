package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.SolidTableauHook;

/**
 * A258583 Number of solid standard Young tableaux of shape [[{n}^n],[n]].
 * @author Gregory Morse
 */
public class A258583 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return SolidTableauHook.count(mN, Math.max(0, mN - 1), 1);
  }
}
