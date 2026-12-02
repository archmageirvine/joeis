package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a295.A295316;
import irvine.oeis.a384.A384041;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402781 Sum of the integers k from 1 to n such that gcd(n, k) is an exponentially odd number.
 * @author Gregory Morse
 */
public class A402781 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402781() {
    super(1, (self, n) -> Z.valueOf(n).multiply(self.s(0).add(self.s(1))).divide(2), "", new A295316(), new A384041());
  }
}
