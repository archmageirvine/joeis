package irvine.oeis.a369;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A369326 Array read by ascending antidiagonals: A(n,k) is the number of words of length n over the alphabet [k] and sortable by a (2,1)-pop stack of depth 2.
 * and sortable by a (2,1)-pop stack of depth 2.
 * @author Gregory Morse
 */
public class A369326 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A369326() {
    super(0, "1,-3,-1,2,3,0,0,-3,0,0", "1,-3,-2,2,5,1,0,-3,-2,0");
  }
}
