package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000001;

/**
 * A118712 a(n) = Determinant of n X n circulant matrix whose first row is A000001(1), A000001(2), ..., A000001(n) where A000001(n) = number of groups of order n.
 * @author Gregory Morse
 */
public class A118712 extends LambdaSequence {

  /** Construct the sequence. */
  public A118712() {
    super(1, n -> CirculantDeterminant.fromSequence(Math.toIntExact(n), new A000001().skip(1)));
  }
}
