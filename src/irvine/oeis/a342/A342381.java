package irvine.oeis.a342;

import irvine.oeis.a000.A000354;
import irvine.oeis.triangle.BinomialScaledTriangle;

/**
 * A342381 Triangle read by rows: T(n,k) is the number of symmetries of the n-dimensional hypercube that fix exactly 2*k facets; n,k &gt;= 0.
 * @author Gregory Morse
 */
public class A342381 extends BinomialScaledTriangle {

  /** Construct the sequence. */
  public A342381() {
    super(new A000354(), false);
  }
}
