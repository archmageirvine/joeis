package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247290 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having k uhd strings.
 * @author Gregory Morse
 */
public class A247290 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247290() {
    super(Mode.EXCURSION, Statistic.LIGHT_HUMP);
  }
}
