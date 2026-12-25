package irvine.oeis.a264;

import irvine.oeis.gf.CompositionalPowerSequence;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A264230 G.f. A(x) satisfies: A(x)^3 = A( x^3/(1-9*x) ), with A(0) = 0.
 * @author Gregory Morse
 */
public class A264230 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A264230() {
    super(3, 3, new GeneratingFunctionSequence(new long[] {1}, new long[] {1, -9}));
  }
}
