package irvine.oeis.a177;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A177147 a(n) = determinant of n X n circulant matrix whose first row consists of the first n positive triangular numbers.
 * @author Gregory Morse
 */
public class A177147 extends LambdaSequence {

  /** Construct the sequence. */
  public A177147() {
    super(0, n -> CirculantDeterminant.triangular(n, true));
  }
}
