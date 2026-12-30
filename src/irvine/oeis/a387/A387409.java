package irvine.oeis.a387;

import irvine.oeis.Combiner;

/**
 * A387409 Partial sums of A387422 minus partial sums of A387412.
 * @author Gregory Morse
 */
public class A387409 extends Combiner {

  /** Construct the sequence. */
  public A387409() {
    super(1, new A387407(), new A387408(), SUBTRACT);
  }
}
