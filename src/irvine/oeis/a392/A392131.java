package irvine.oeis.a392;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A392131 a(n) is the determinant of the n X n circulant matrix whose rows are formed by successively rotating the vector (A000129(0), A000129(1), ..., A000129(n-1)) right.
 * @author Gregory Morse
 */
public class A392131 extends LambdaSequence {

  /** Construct the sequence. */
  public A392131() {
    super(0, CirculantDeterminant::pell);
  }
}
