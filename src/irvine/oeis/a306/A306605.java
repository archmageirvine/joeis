package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.transform.FactorialDigitArithmetic;
import irvine.oeis.triangle.LambdaArray;

/**
 * A306605 Square array T(n, k) read by antidiagonals upwards, n &gt;= 0 and k &gt;= 0: for any m &gt;= 0, let f_m be the representation of m in the factorial number system: for any i &gt;= 0, 0 &lt;= f_m(i) &lt;= i and m = Sum_{i &gt;= 0} f_m(i) * i!; the representation of T(n, k) in the factorial number system, say g, satisfies g(i) = f_n(f_k(i)) for any i &gt;= 0.
 * @author Gregory Morse
 */
public class A306605 extends LambdaArray {

  /** Construct the sequence. */
  public A306605() {
    super(0, 0, 0, 1, (n, k) -> FactorialDigitArithmetic.compose(Z.valueOf(n), Z.valueOf(k)));
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : FactorialDigitArithmetic.compose(Z.valueOf(n), Z.valueOf(k));
  }
}
