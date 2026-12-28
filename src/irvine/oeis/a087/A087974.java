package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087974 Largest value of number of distinct prime factors arising in the 3x+1 iteration trajectory started with n.
 * @author Sean A. Irvine
 */
public class A087974 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    long max = 0;
    Z t = Z.valueOf(++mN);
    while (!t.isOne()) {
      max = Math.max(max, Functions.OMEGA.l(t));
      t = Functions.COLLATZ.z(t);
    }
    return Z.valueOf(max);
  }
}
