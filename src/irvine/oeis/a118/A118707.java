package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A118707 a(n) = determinant of n X n circulant matrix whose first row is the first n square numbers 0, 1, ..., (n-1)^2.
 * @author Gregory Morse
 */
public class A118707 extends LambdaSequence {

  /** Construct the sequence. */
  public A118707() {
    super(0, n -> CirculantDeterminant.powers(Math.toIntExact(n), 0, 2));
  }
}
