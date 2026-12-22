package irvine.oeis.a118;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A118702 a(n) = determinant of n X n circulant matrix whose first row is the first n Lucas numbers A000032, from L(0) to L(n-1).
 * @author Gregory Morse
 */
public class A118702 extends LambdaSequence {

  /** Construct the sequence. */
  public A118702() {
    super(0, CirculantDeterminant::lucas);
  }
}
