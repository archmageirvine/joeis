package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a048.A048105;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402882 Number of ways to write n = x*y with 1 &lt;= x &lt;= n, 1 &lt;= y &lt;= n, where x or y (or both) is divisible by a square &gt; 1.
 * @author Gregory Morse
 */
public class A402882 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402882() {
    super(1, (self, n) -> Z.TWO.multiply(self.s(0)).subtract(self.s(1)), "", new A048105(), new A402325());
  }
}
