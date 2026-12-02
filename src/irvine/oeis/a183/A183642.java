package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183642 T(n,k) = number of (n+1) X (k+1) 0..3 arrays with every 2 X 2 subblock summing to 6.
 * @author Gregory Morse
 */
public class A183642 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183642() {
    super(1, 2, 2, 4, Rule.SUM, false, 6);
  }
}
