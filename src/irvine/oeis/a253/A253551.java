package irvine.oeis.a253;

import irvine.oeis.a156.A156552;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A253551 Square array: A(row,col) = 2^(row-1) * 1+(2*A156552(col)) = A156552(A246278(row,col)), read by antidiagonals A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), ...
 * @author Gregory Morse
 */
public class A253551 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A253551() {
    super(1, PrimeShiftStatistics.of(new A156552()));
  }
}
