package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A381624 For any nonnegative integer n with ternary expansion Sum_{k &gt;= 0} t_k * 3^k, a(n) = Sum_{k &gt;= 0} t_k * (2^(k+1) - 1).
 * @author Gregory Morse
 */
public class A381624 extends LambdaSequence {

  /** Construct the sequence. */
  public A381624() {
    super(0, n -> ZUtils.iterate(n, 3, Z.ZERO, (s, d, e) -> s.add(Z.ONE.shiftLeft(e + 1).subtract(1).multiply(d))));
  }
}
