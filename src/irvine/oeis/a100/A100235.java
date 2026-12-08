package irvine.oeis.a100;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A100235 Triangle, read by rows, of the coefficients of [x^k] in G100234(x)^n such that the row sums are 6^n-1 for n&gt;0, where G100234(x) is the g.f. of A100234.
 * n&gt;0, where G100234(x) is the g.f. of A100234.
 * @author Gregory Morse
 */
public class A100235 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A100235() {
    super(0, "1,0,-2,0,0,6", "1,-1,-6,0,2,4,0,0,-1,1");
  }
}
