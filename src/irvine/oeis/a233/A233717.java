package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233717 T(n,k) = Number of (n+1) X (k+1) 0..4 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 14 (14 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233717 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233717() {
    super(1, 2, 2, 5, Rule.EDGE_SQUARE, false, 14);
  }
}
