package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a112.A112526;
import irvine.oeis.a384.A384039;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402779 Sum of the integers k from 1 to n such that gcd(n, k) is a powerful number.
 * @author Gregory Morse
 */
public class A402779 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402779() {
    super(1, (self, n) -> Z.valueOf(n).multiply(self.s(0).add(self.s(1))).divide(2), "", new A112526(), new A384039());
  }
}
