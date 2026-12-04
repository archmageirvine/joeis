package irvine.oeis.a275;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.triangle.MixedRadixSquare;

/**
 * A275730 Square array A(n,d): overwrite with zero the digit at position d from right (indicating radix d+2) in the factorial base representation of n, then convert back to decimal, read by descending antidiagonals as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), etc.
 * factorial base representation of n, then convert back to decimal, read by descending antidiagonals as A(0,0),
 * A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), etc.
 * @author Gregory Morse
 */
public class A275730 extends MixedRadixSquare {

  /** Construct the sequence. */
  public A275730() {
    super(-1, FactorialBaseDigits::clearDigit);
  }
}
