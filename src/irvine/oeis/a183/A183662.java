package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183662 T(n,k) = Number of (n+1) X (k+1) 0..5 arrays with every 2 X 2 subblock summing to 10.
 * @author Gregory Morse
 */
public class A183662 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183662() {
    super(1, 2, 2, 6, Rule.SUM, false, 10);
  }
}
