package irvine.oeis.a392;

import irvine.oeis.CirculantPermanent;
import irvine.oeis.LambdaSequence;

/**
 * A392679 a(n) is the permanent of an n X n circulant matrix whose first row is given by the first n cube numbers 0, 1, ..., (n-1)^3.
 * @author Gregory Morse
 */
public class A392679 extends LambdaSequence {

  /** Construct the sequence. */
  public A392679() {
    super(0, n -> CirculantPermanent.cubes(Math.toIntExact(n)));
  }
}
