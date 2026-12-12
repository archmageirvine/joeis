package irvine.oeis.a386;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A386487 A386482(n) - n.
 * @author Gregory Morse
 */
public class A386487 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A386487() {
    super(1, new A386482(), (n, k) -> k.subtract(n));
  }
}
