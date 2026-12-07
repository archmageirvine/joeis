package irvine.oeis.a356;

import irvine.oeis.a258.A258851;
import irvine.oeis.triangle.PrimeShiftArray;
import irvine.oeis.triangle.PrimeShiftStatistics;

/**
 * A356155 The pi-based arithmetic derivative applied to prime shift array: Square array A(n,k) = A258851(A246278(n,k)), read by falling antidiagonals.
 * A258851(A246278(n,k)), read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A356155 extends PrimeShiftArray {

  /** Construct the sequence. */
  public A356155() {
    super(1, PrimeShiftStatistics.of(new A258851()));
  }
}
