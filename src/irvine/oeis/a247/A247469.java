package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247469 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having k weak peaks.
 * @author Gregory Morse
 */
public class A247469 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247469() {
    super(Mode.EXCURSION, Statistic.WEAK_PEAK);
  }
}
