package irvine.oeis.a158;

import irvine.oeis.triangle.IterationNumeratorTriangle;

/**
 * A158830 Triangle, read by rows n&gt;=1, where row n is the n-th differences of column n of array A158825, where the g.f. of row n of A158825 is the n-th iteration of x*Catalan(x).
 * the g.f. of row n of A158825 is the n-th iteration of x*Catalan(x).
 * @author Gregory Morse
 */
public class A158830 extends IterationNumeratorTriangle {

  /** Construct the sequence. */
  public A158830() {
    super(1, new A158835(), 1);
  }
}
