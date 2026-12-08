package irvine.oeis.a100;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A100229 Triangle, read by rows, of the coefficients of [x^k] in G100228(x)^n such that the row sums are 4^n-1 for n&gt;0, where G100228(x) is the g.f. of A100228.
 * n&gt;0, where G100228(x) is the g.f. of A100228.
 * @author Gregory Morse
 */
public class A100229 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A100229() {
    super(0, "1,0,-2,0,0,4", "1,-1,-4,0,2,2,0,0,-1,1");
  }
}
