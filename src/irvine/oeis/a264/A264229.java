package irvine.oeis.a264;

import irvine.oeis.gf.CompositionalPowerSequence;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A264229 G.f. A(x) satisfies: A(x)^3 = A( x^3/(1-6*x) ), with A(0) = 0.
 * @author Gregory Morse
 */
public class A264229 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A264229() {
    super(3, 3, new GeneratingFunctionSequence(new long[] {1}, new long[] {1, -6}));
  }
}
