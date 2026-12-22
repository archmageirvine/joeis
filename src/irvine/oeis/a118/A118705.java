package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A118705 a(n) = determinant of n X n circulant matrix whose first row is the first n triangular numbers A000217(0), A000217(1), ... A000217(n-1).
 * @author Gregory Morse
 */
public class A118705 extends LambdaSequence {

  /** Construct the sequence. */
  public A118705() {
    super(1, n -> CirculantDeterminant.triangular(n, false));
  }
}
