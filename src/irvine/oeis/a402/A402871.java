package irvine.oeis.a402;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402871 Number of integer lattice points (x,y) satisfying (2*x*(4*n + 1))^2 + (2*y*(4*n - 1))^2 &lt;= ((4*n - 1)*(4*n + 1))^2.
 * @author Sean A. Irvine
 */
public class A402871 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Z v = Z.valueOf(4 * mN + 1);
    final Z u = v.square();
    final Z w = Z.valueOf(4 * mN - 1);
    final Z t = w.multiply(v).square();
    return Integers.SINGLETON.sum(1, 2 * mN - 1,
      x -> t.subtract(u.multiply(Z.valueOf(2 * x).square())).sqrt().divide(w.multiply2()).multiply2().add(1))
      .multiply2()
      .add(v);
  }
}

