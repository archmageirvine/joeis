package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234114 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 12.
 * @author Gregory Morse
 */
public class A234114 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234114() {
    super(1, 2, 2, 5, Rule.ALL_ABS, false, 12);
  }
}
