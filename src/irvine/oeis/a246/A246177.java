package irvine.oeis.a246;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A246177 Triangle read by rows: T(n,k) is the number of weighted lattice paths in B(n) such that the area between the x-axis and the path is k.
 * @author Gregory Morse
 */
public class A246177 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A246177() {
    super(Mode.EXCURSION, Statistic.AREA);
  }
}
