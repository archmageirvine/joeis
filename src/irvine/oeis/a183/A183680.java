package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183680 T(n,k)=Number of (n+1)X(k+1) 0..7 arrays with every 2X2 subblock summing to 14.
 * @author Gregory Morse
 */
public class A183680 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183680() {
    super(1, 2, 2, 8, Rule.SUM, false, 14);
  }
}
