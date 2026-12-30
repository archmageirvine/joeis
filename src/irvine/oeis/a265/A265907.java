package irvine.oeis.a265;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * A265907 a(1) = 1; for n &gt; 1, a(n) = a(n-1) + A255411(a(n-1)).
 * @author Gregory Morse
 */
public class A265907 extends A265905 {

  @Override
  protected Z shift(final Z n) {
    final List<Z> digits = ZUtils.factorialBaseList(n);
    Z res = Z.ZERO;
    for (int k = 0; k < digits.size(); ++k) {
      final Z d = digits.get(k);
      res = res.multiply(digits.size() - k + 2L).add(d.isZero() ? d : d.add(1));
    }
    return res.multiply2();
  }
}
