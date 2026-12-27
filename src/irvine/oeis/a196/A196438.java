package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A196438 a(n) is the number of integers k &lt;= n such that GCQ_A(n, k) &gt;= 2 (see definition in comments).
 * @author Gregory Morse
 */
public class A196438 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A196438() {
    super(1, new A196437(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
