package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001358;

/**
 * A118713 a(n) = determinant of n X n circulant matrix whose first row is A001358(1), A001358(2), ..., A001358(n) where A001358(n) = n-th semiprime.
 * @author Gregory Morse
 */
public class A118713 extends LambdaSequence {

  /** Construct the sequence. */
  public A118713() {
    super(1, n -> CirculantDeterminant.fromSequence(Math.toIntExact(n), new A001358()));
  }
}
