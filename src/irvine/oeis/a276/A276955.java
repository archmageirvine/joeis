package irvine.oeis.a276;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.IteratedDispersion;

/**
 * A276955 Square array A(row,col): A(row,1) = A273670(row-1), and for col &gt; 1, A(row,col) = A153880(A(row,col-1)); Dispersion of factorial base left shift A153880.
 * @author Gregory Morse
 */
public class A276955 extends IteratedDispersion {

  /** Construct the sequence. */
  public A276955() {
    super(FactorialBaseDigits::shiftLeft, false);
  }
}
