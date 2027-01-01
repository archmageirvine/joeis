package irvine.oeis.a216;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A216022 Largest number m such that the Collatz trajectory starting at n contains all numbers not greater than m.
 * @author Gregory Morse
 */
public class A216022 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A216022() {
    super(1, new A216059(), k -> k.subtract(1));
  }
}
