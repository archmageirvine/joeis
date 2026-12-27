package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A381607 For any nonnegative integer n with ternary expansion Sum_{k &gt;= 0} t_k * 3^k, a(n) = Sum_{k &gt;= 0} t_k * A000045(2*k + 2).
 * @author Gregory Morse
 */
public class A381607 extends LambdaSequence {

  /** Construct the sequence. */
  public A381607() {
    super(0, n -> ZUtils.iterate(n, 3, Z.ZERO, (s, d, e) -> s.add(Functions.FIBONACCI.z(2L * e + 2).multiply(d))));
  }
}
