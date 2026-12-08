package irvine.oeis.a100;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A100232 Triangle, read by rows, of the coefficients of [x^k] in G100231(x)^n such that the row sums are 5^n-1 for n&gt;0, where G100231(x) is the g.f. of A100231.
 * n&gt;0, where G100231(x) is the g.f. of A100231.
 * @author Gregory Morse
 */
public class A100232 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A100232() {
    super(0, "1,0,-2,0,0,5", "1,-1,-5,0,2,3,0,0,-1,1");
  }
}
