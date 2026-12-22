package irvine.oeis.a392;

import irvine.oeis.CirculantPermanent;
import irvine.oeis.LambdaSequence;

/**
 * A392132 a(n) is the permanent of the n X n circulant matrix whose rows are formed by successively rotating the vector (A000129(0), A000129(1), ..., A000129(n-1)) right.
 * @author Gregory Morse
 */
public class A392132 extends LambdaSequence {

  /** Construct the sequence. */
  public A392132() {
    super(0, n -> CirculantPermanent.pell(Math.toIntExact(n)));
  }
}
