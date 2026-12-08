package irvine.oeis.a138;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A138476 Triangle read by rows: expansion of (1 + 3*x^2)/(1 - x*(2*y-x)).
 * @author Gregory Morse
 */
public class A138476 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A138476() {
    super(0, "1,0,0,3,0,0", "1,0,-2,1,0,0");
  }
}
