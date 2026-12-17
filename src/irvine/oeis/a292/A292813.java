package irvine.oeis.a292;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A292813 G.f.: A(x) satisfies: A( 5*x - 4*A(x) ) = x - 9*x^2.
 * @author Gregory Morse
 */
public class A292813 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A292813() {
    super(1, -4, -9);
  }
}
