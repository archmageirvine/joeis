package irvine.oeis.a281;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a279.A279928;

/**
 * A281266 Main diagonal of A279928.
 * @author Gregory Morse
 */
public class A281266 extends LambdaSequence {

  /** Construct the sequence. */
  public A281266() {
    super(0, n -> new A279928().matrixElement(n, n));
  }
}
