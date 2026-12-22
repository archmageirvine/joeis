package irvine.oeis.a306;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A306598 Determinant of the circulant matrix whose first column corresponds to the divisors of n.
 * @author Gregory Morse
 */
public class A306598 extends LambdaSequence {

  /** Construct the sequence. */
  public A306598() {
    super(1, CirculantDeterminant::divisors);
  }
}
