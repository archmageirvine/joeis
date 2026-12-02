package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A251343 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock summing to a nonzero multiple of 3.
 * @author Gregory Morse
 */
public class A251343 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A251343() {
    super(1, 2, 2, 4, Rule.SUM_MULTIPLE, false, 3);
  }
}
