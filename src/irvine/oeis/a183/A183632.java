package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183632 T(n,k) = number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock summing to 4.
 * @author Gregory Morse
 */
public class A183632 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183632() {
    super(1, 2, 2, 3, Rule.SUM, false, 4);
  }
}
