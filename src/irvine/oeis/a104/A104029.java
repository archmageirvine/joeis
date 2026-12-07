package irvine.oeis.a104;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A104029 Triangle, read by rows, of pairwise sums of trinomial coefficients (A027907).
 * @author Gregory Morse
 */
public class A104029 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A104029() {
    super(0, "1,0,-1", "1,-2,-2,1,1,1");
  }
}
