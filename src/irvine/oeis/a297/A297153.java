package irvine.oeis.a297;

import irvine.oeis.a083.A083254;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A297153 Reversing binary representation of A083254(n), 2*phi(n) - n.
 * @author Gregory Morse
 */
public class A297153 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A297153() {
    super(1, new A083254(), v -> v.signum() > 0 ? v.subtract(1).xor(v.multiply2().subtract(1)) : v.negate().xor(v.negate().multiply2()));
  }
}
