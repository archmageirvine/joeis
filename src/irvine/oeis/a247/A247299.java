package irvine.oeis.a247;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A247299 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having a total of k h- and H-steps at level 0.
 * @author Gregory Morse
 */
public class A247299 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A247299() {
    super(Mode.EXCURSION, Statistic.GROUND_FLAT);
  }
}
