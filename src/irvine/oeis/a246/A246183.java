package irvine.oeis.a246;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A246183 Triangle read by rows: T(n,k) is the number of weighted lattice paths B(n) having k HH's. B(n) is the set of lattice paths of weight n that start in (0,0), end on the horizontal axis and never go below this axis, whose steps are of the following four kinds: a (1,0)-step h of weight 1; a (1,0)-step H of weight 2; a (1,1)-step u of weight 2; a (1,-1)-step d of weight 1. The weight of a path is the sum of the weights of its steps.
 * @author Gregory Morse
 */
public class A246183 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A246183() {
    super(Mode.EXCURSION, Statistic.HEAVY_PAIR);
  }
}
