package irvine.oeis.a306;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A306595 Determinant of the circulant matrix whose first column corresponds to the binary digits of n.
 * @author Gregory Morse
 */
public class A306595 extends LambdaSequence {

  /** Construct the sequence. */
  public A306595() {
    super(0, CirculantDeterminant::binaryDigits);
  }
}
