package irvine.oeis.a291;

import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A291198 G.f. A(x) satisfies: A( 3*x - 2*A(x) ) = x - x^2.
 * @author Gregory Morse
 */
public class A291198 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A291198() {
    super(1, -2, -1);
  }
}
