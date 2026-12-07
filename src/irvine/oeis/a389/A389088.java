package irvine.oeis.a389;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.triangle.PrimeShiftArray;

/**
 * A389088 Prime shift array for A332818: Square array read by antidiagonals: A(1,col) = 2*col, and for row &gt; 1, A(row,col) = A332818(A(row-1,col)).
 * A(row,col) = A332818(A(row-1,col)).
 * @author Gregory Morse
 */
public class A389088 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A389088() {
    super(1, false, k -> Z.valueOf(2 * (k + 1L)), new PrimeShiftFactors(true), FactorSequence::product);
  }
}
