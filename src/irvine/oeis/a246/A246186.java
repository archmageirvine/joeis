package irvine.oeis.a246;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A246186 Triangle read by rows: T(n,k) is the number of weighted lattice paths in B(n) having k ascents. The members of B(n) are paths of weight n that start at (0,0), end on but never go below the horizontal axis, and whose steps are of the following four kinds: an (1,0)-step with weight 1, an (1,0)-step with weight 2, a (1,1)-step with weight 2, and a (1,-1)-step with weight 1. The weight of a path is the sum of the weights of its steps. An ascent is a maximal sequence of consecutive (1,1)-steps.
 * @author Gregory Morse
 */
public class A246186 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A246186() {
    super(Mode.EXCURSION, Statistic.ASCENT);
  }
}
