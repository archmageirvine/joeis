package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247294 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having a total of k uhd and uHd strings.
 * @author Gregory Morse
 */
public class A247294 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247294() {
    super(Mode.EXCURSION, Statistic.SINGLE_FLAT_HUMP);
  }
}
