package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A251300 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock summing to 3 6 or 9.
 * @author Gregory Morse
 */
public class A251300 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251300() {
    super(1, 2, 2, 4, Rule.SUM, false, 3, 6, 9);
  }
}
