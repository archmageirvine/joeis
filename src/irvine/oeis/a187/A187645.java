package irvine.oeis.a187;

import irvine.oeis.ConstantThreeByThreeSumArray;

/**
 * A187645 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with each 3X3 subblock having sum 9.
 * @author Gregory Morse
 */
public class A187645 extends ConstantThreeByThreeSumArray {

  /** Construct the sequence. */
  public A187645() {
    super(1, 3, 3, 3, 9);
  }
}
