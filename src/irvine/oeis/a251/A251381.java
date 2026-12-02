package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A251381 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock summing to 5 6 or 7.
 * @author Gregory Morse
 */
public class A251381 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251381() {
    super(1, 2, 2, 4, Rule.SUM, false, 5, 6, 7);
  }
}
