package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234152 T(n,k)=Number of (n+1)X(k+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 10 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A234152 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234152() {
    super(1, 2, 2, 6, Rule.EDGE_ABS, true, 10);
  }
}
