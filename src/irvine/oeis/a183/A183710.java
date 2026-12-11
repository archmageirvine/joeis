package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A183710 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays with every 2 X 2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183710 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183710() {
    super(1, 2, 2, 4, Rule.NONSINGULAR, false, true);
  }
}
