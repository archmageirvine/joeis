package irvine.oeis.a401;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A401796 Triangle read by rows: T(n,k) is the number of circular words of length n over the alphabet {0,1,2} avoiding the circular subwords 11, 21, 12 with k 2's.
 * avoiding the circular subwords 11, 21, 12 with k 2's.
 * @author Gregory Morse
 */
public class A401796 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A401796() {
    super(0, "3,-2,-2,-1,0,0", "1,-1,-1,-1,0,0,0,1,0,0");
  }
}
