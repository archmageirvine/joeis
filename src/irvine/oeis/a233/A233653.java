package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233653 T(n,k)=Number of (n+1)X(k+1) 0..5 arrays with every 2X2 subblock having the sum of the squares of the edge differences equal to 14 (14 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A233653 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233653() {
    super(1, 2, 2, 6, Rule.EDGE_SQUARE, false, 14);
  }
}
