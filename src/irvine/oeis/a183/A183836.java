package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;

/**
 * A183836 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with each element of every 2X2 subblock being the sum mod 3 of two others.
 * @author Gregory Morse
 */
public class A183836 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A183836() {
    super(1, 2, 2, 3, Rule.PAIR_SUM_MOD, false, false, 3);
  }
}
