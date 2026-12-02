package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A184217 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock sum greater than 6.
 * @author Gregory Morse
 */
public class A184217 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A184217() {
    super(1, 2, 2, 4, Rule.SUM_GT, false, 6);
  }
}
