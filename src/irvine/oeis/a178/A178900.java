package irvine.oeis.a178;

import irvine.math.z.Z;
import irvine.oeis.a001.A001220;

/**
 * A178900 First nonzero value of (a^(p-1) - 1) mod p^2, for a &gt; 0 coprime to the n-th Wieferich prime p.
 * @author Georg Fischer
 */
public class A178900 extends A001220 {

  @Override
  public Z next() {
    final Z p = super.next();
    final Z exp = p.subtract(1);
    final Z mod = p.square();
    for (Z a = Z.TWO; ; a = a.add(1)) {
      final Z t = a.modPow(exp, mod);
      if (!t.isZero() && !t.isOne()) {
        return t.subtract(1);
      }
    }
  }
}
