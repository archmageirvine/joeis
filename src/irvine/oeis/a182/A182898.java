package irvine.oeis.a182;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A182898 Triangle read by rows: T(n,k) is the number of weighted lattice paths in L_n having k returns to the horizontal axis (both from above and below). The members of L_n are paths of weight n that start at (0,0) , end on the horizontal axis and whose steps are of the following four kinds: an (1,0)-step with weight 1, an (1,0)-step with weight 2, a (1,1)-step with weight 2, and a (1,-1)-step with weight 1. The weight of a path is the sum of the weights of its steps.
 * @author Gregory Morse
 */
public class A182898 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A182898() {
    super(Mode.FREE, Statistic.RETURN);
  }
}
