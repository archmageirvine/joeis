package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183672 T(n,k) = number of (n+1) X (k+1) 0..6 arrays with every 2 X 2 subblock summing to 12.
 * @author Gregory Morse
 */
public class A183672 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183672() {
    super(1, 2, 2, 7, Rule.SUM, false, 12);
  }
}
