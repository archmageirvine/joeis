package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234405 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 12.
 * @author Gregory Morse
 */
public class A234405 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234405() {
    super(1, 2, 2, 7, Rule.EDGE_ABS, false, 12);
  }
}
