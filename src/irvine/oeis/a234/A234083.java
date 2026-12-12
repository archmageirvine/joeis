package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234083 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 10 (10 maximizes T(1,1)).
 * @author Gregory Morse
 */
public class A234083 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234083() {
    super(1, 2, 2, 5, Rule.ALL_ABS, false, 10);
  }
}
