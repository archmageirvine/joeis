package irvine.oeis.a100;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A100226 Triangle, read by rows, of the coefficients of [x^k] in G100225(x)^n such that the row sums are 3^n-1 for n&gt;0, where G100225(x) is the g.f. of A100225.
 * n&gt;0, where G100225(x) is the g.f. of A100225.
 * @author Gregory Morse
 */
public class A100226 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A100226() {
    super(0, "1,0,-2,0,0,3", "1,-1,-3,0,2,1,0,0,-1,1");
  }
}
