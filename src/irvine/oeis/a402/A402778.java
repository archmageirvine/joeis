package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a010.A010057;
import irvine.oeis.a078.A078429;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402778 Sum of the integers k from 1 to n such that gcd(n, k) is a cube.
 * @author Gregory Morse
 */
public class A402778 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402778() {
    super(1, (self, n) -> Z.valueOf(n).multiply(self.s(0).add(self.s(1))).divide(2), "", new A010057(), new A078429());
  }
}
