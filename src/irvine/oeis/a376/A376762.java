package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a020.A020900;
import irvine.oeis.a210.A210497;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A376762 Number of composite numbers c in the range prime(n) &lt; c &lt;= 2*prime(n+1).
 * @author Gregory Morse
 */
public class A376762 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A376762() {
    super(1, (n, s) -> s[1].a(n).subtract(s[0].a(n + 1)).add(Z.valueOf(n)),
      source(1, new A020900()), source(1, new A210497()));
  }
}
