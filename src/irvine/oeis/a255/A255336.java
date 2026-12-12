package irvine.oeis.a255;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005811;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A255336 a(n) = A005811(A255056(n)); After the initial zero, the first differences of A255056.
 * @author Gregory Morse
 */
public class A255336 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A255336() {
    super(0, DirectSequence.create(new A005811()), new A255056());
  }
}
