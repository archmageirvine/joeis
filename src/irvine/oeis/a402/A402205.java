package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402205 a(n) = lim_{k-&gt;oo} A400943((2*n-1)*2^k).
 * @author Sean A. Irvine
 */
public class A402205 extends Sequence1 {

  // After Siegfried Pohl

  private int mN = 0;

  private boolean win(final Z loNum, final Z loDen, final Z hiNum, final Z hiDen) {
    Z xNum = Z.ONE;
    Z xDen = Z.ONE;
    // while x <= lo
    while (xNum.multiply(loDen).compareTo(loNum.multiply(xDen)) <= 0) {
      xNum = xNum.multiply2();
    }
    // while x/2 > lo
    while (xNum.multiply(loDen).compareTo(loNum.multiply(xDen).multiply2()) > 0) {
      xDen = xDen.multiply2();
    }
    // x < hi
    return xNum.multiply(hiDen).compareTo(hiNum.multiply(xDen)) < 0;
  }

  private boolean reach(final Z b, final Z a, final int j) {
    return win(a, b, a.multiply(j + 1), b.multiply(j));
  }

  private Set<Z> divisors(final Z n) {
    final Set<Z> result = new TreeSet<>();
    for (final Z d : Jaguar.factor(n).divisors()) {
      result.add(d.makeOdd());
    }
    return result;
  }

  @Override
  public Z next() {
    final Z q = Z.valueOf(2L * ++mN - 1);
    Set<Z> s = divisors(q);
    int j = 1;
    while (true) {
      final Set<Z> t = divisors(q.multiply(j + 1));
      final Set<Z> nw = new HashSet<>();
      for (final Z b : t) {
        for (final Z a : s) {
          if (reach(b, a, j)) {
            nw.add(b);
            break;
          }
        }
      }
      if (nw.isEmpty()) {
        return Z.valueOf(j);
      }
      s = nw;
      ++j;
    }
  }
}
