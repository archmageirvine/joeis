package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A196440 a(n) = the sum of numbers k &lt;= n such that GCQ_A(n, k) &gt;= 2 (see definition in comments).
 * @author Gregory Morse
 */
public class A196440 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A196440() {
    super(1, new A196439(), (n, v) -> Functions.TRIANGULAR.z(n).subtract(v));
  }
}
