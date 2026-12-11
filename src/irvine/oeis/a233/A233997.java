package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A233997 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock having the sum of the absolute values of all six edge and diagonal differences equal to 18.
 * @author Gregory Morse
 */
public class A233997 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A233997() {
    super(1, 2, 2, 7, Rule.ALL_ABS, false, 18);
  }
}
