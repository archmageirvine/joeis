package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;

/**
 * A251258 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with every 2X2 subblock having a single 1 or two 1s on the same edge.
 * @author Gregory Morse
 */
public class A251258 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251258() {
    super(1, 2, 2, 2, Rule.SINGLE_OR_PAIR, false, false, 0);
  }
}
