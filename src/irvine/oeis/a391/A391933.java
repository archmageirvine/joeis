package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A391933 Irregular triangle T(n, k) = Product_{i=1..n} prime(i)^(k mod prime(i)), with n &gt;= 0, and 0 &lt;= k &lt; A002110(n), read by rows.
 * @author Gregory Morse
 */
public class A391933 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A391933() {
    super(0, new A391930(), Functions.PRIMORIAL_BASE_EXP::z);
  }
}
