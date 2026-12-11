package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A234208 T(n,k)=Number of (n+1)X(k+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 15.
 * @author Gregory Morse
 */
public class A234208 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A234208() {
    super(1, 2, 2, 6, Rule.ALL_ABS, false, 15);
  }
}
