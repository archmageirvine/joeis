package irvine.oeis.a246;

import irvine.oeis.triangle.WeightedLatticePathTriangle;

/**
 * A246187 Triangle read by rows: T(n,k) is the number of weighted lattice paths in F[n] having length k (length = number of steps). The members of F[n] are paths of weight n that start at (0,0), do not go below the horizontal axis, and whose steps are of the following four kinds: an (1,0)-step with weight 1, an (1,0)-step with weight 2, a (1,1)-step with weight 2, and a (1,-1)-step with weight 1. The weight of a path is the sum of the weights of its steps.
 * @author Gregory Morse
 */
public class A246187 extends WeightedLatticePathTriangle {

  /** Construct the sequence. */
  public A246187() {
    super(Mode.MEANDER, Statistic.LENGTH);
  }
}
