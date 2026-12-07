package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A251616 T(n,k)=Number of (n+1)X(k+1) 0..6 arrays with every 2X2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251616 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251616() {
    super(1, 2, 2, 7, Rule.SUM_PRIME, false);
  }
}
