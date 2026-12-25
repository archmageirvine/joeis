package irvine.oeis.a259;

import irvine.oeis.gf.CompositionalPowerSequence;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A259117 G.f. A(x) satisfies: A(x)^2 = A( x^2*(1+x)/(1-x) ), with A(0) = 0.
 * @author Gregory Morse
 */
public class A259117 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A259117() {
    super(2, 2, new GeneratingFunctionSequence(new long[] {1, 1}, new long[] {1, -1}));
  }
}
