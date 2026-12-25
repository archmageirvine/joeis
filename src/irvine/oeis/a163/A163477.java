package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163477 Row sums of A163357 and A163359 divided by 4.
 * @author Gregory Morse
 */
public class A163477 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A163477() {
    super(0, new A163365(), t -> t.divide(4));
  }
}
