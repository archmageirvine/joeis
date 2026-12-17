package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;

/**
 * A251292 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with every 2X2 subblock having a single 1 or two 1s on the same edge or main diagonally.
 * @author Gregory Morse
 */
public class A251292 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251292() {
    super(1, 2, 2, 2, Rule.SINGLE_OR_PAIR, false, false, 1);
  }
}
