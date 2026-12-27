package irvine.oeis.a196;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A196442 a(1) = a(2) = 1; for n &gt;= 2, a(n) is the product of number k &lt;= n such that GCQ_A(n, k) &gt;= 2 (see definition in comments).
 * @author Gregory Morse
 */
public class A196442 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A196442() {
    super(1, new A196441(), (n, v) -> Functions.FACTORIAL.z(n).divide(v));
  }
}
