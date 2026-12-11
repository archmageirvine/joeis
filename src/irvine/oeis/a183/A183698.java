package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183698 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183698 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183698() {
    super(1, 2, 2, 3, Rule.NONSINGULAR, false, true);
  }
}
