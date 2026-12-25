package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A306584 For any n &gt;= 0, let f_n be the representation of n in the factorial number system: for any i &gt;= 0, 0 &lt;= f_n(i) &lt;= i and n = Sum_{i &gt;= 0} f_n(i) * i!. The representation of a(n) in the factorial number system, say g, satisfies g(i) = f_n(f_n(i)) for any i &gt;= 0.
 * @author Gregory Morse
 */
public class A306584 extends LambdaSequence {

  /** Construct the sequence. */
  public A306584() {
    super(0, n -> FactorialDigitArithmetic.compose(Z.valueOf(n), Z.valueOf(n)));
  }
}
