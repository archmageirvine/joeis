package irvine.oeis.a246;

import irvine.factor.util.FactorSequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A246279 Transpose of array A246278: A(row,1) = 2*row, and for col &gt; 1, A(row,col) = A003961(A(row,col-1)).
 * @author Gregory Morse
 */
public class A246279 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A246279() {
    super(1, true, FactorSequence::product);
  }
}
