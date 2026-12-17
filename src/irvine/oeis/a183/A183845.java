package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;

/**
 * A183845 T(n,k) = Number of (n+1) X (k+1) binary arrays with each element of every 2 X 2 subblock being the sum mod 2 of two others.
 * @author Gregory Morse
 */
public class A183845 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183845() {
    super(1, 2, 2, 2, Rule.PAIR_SUM_MOD, false, false, 2);
  }
}
