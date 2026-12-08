package irvine.oeis.a401;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A401795 Triangle read by rows: T(n,k) is the number of nonempty convex vertex sets with diameter k in the n-Fibonacci cube graph.
 * n-Fibonacci cube graph.
 * @author Gregory Morse
 */
public class A401795 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A401795() {
    super(0, "1,1,0,0,-1,0", "1,-1,-1,-1,0,0,0,1,0,0");
  }
}
