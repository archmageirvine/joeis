package irvine.oeis.a181;

import irvine.math.z.ZUtils;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A181756 a(1) = 1, a(2) = 10. For n &gt;= 3, a(n) is found by concatenating the first n-1 terms of the sequence and then dividing the resulting number by a(n-1).
 * @author Gregory Morse
 */
public class A181756 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A181756() {
    super(1, (self, n) -> ZUtils.concatenate(1, n - 1, self::a).divide(self.a(n - 1)), "1,10");
  }
}
