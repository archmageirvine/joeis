package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A251335 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock summing to 2 4 or 6.
 * @author Gregory Morse
 */
public class A251335 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251335() {
    super(1, 2, 2, 3, Rule.SUM, false, 2, 4, 6);
  }
}
