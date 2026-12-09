package irvine.oeis.a296;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A296559 Triangle read by rows: T(n,k) is the number of compositions of n having k parts equal to 1 or 2 (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A296559 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A296559() {
    super(new long[] {1, -1}, new long[] {1, -1, -1, 0, 0, 0, -1, 1});
  }
}
