package irvine.oeis.a256;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256488 a(n) = A256487(n)/2 = (A254100(n) - A219178(n))/2.
 * @author Gregory Morse
 */
public class A256488 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A256488() {
    super(1, new A256487(), t -> t.divide(2));
  }
}
