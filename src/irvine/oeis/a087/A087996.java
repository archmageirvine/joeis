package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087996 Residues when (n+rev[n]) is divided by abs(n-rev[n]); zero if n=rev[n] (when n is palindromic), or when the quotient is an integer (see A087993).
 * @author Sean A. Irvine
 */
public class A087996 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long r = Functions.REVERSE.l(++mN);
    if (r == mN) {
      return Z.ZERO;
    }
    return Z.valueOf((r + mN) % Math.abs(mN - r));
  }
}

