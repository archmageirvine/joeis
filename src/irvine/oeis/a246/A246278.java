package irvine.oeis.a246;

import irvine.factor.util.FactorSequence;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A246278 Prime shift array: Square array read by antidiagonals: A(1,col) = 2*col, and for row &gt; 1, A(row,col) = A003961(A(row-1,col)).
 * A003961(A(row-1,col)).
 * @author Gregory Morse
 */
public class A246278 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A246278() {
    super(2, FactorSequence::product);
  }
}
