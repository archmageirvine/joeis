package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247292 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having k uHd strings.
 * @author Gregory Morse
 */
public class A247292 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247292() {
    super(Mode.EXCURSION, Statistic.HEAVY_HUMP);
  }
}
