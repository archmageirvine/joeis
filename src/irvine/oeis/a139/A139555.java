package irvine.oeis.a139;

import irvine.oeis.a065.A065515;
import irvine.oeis.a361.A361373;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A139555 a(n) = number of prime-powers (including 1) that each are &lt;= n and are coprime to n.
 * @author Gregory Morse
 */
public class A139555 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A139555() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A065515(), new A361373());
  }
}
