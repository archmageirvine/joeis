package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A118709 a(n) = determinant of n X n circulant matrix whose first row is the first n cube numbers 0, 1, ..., (n-1)^3.
 * @author Gregory Morse
 */
public class A118709 extends LambdaSequence {

  /** Construct the sequence. */
  public A118709() {
    super(0, n -> CirculantDeterminant.powers(Math.toIntExact(n), 0, 3));
  }
}
