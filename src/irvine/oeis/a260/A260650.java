package irvine.oeis.a260;

import irvine.oeis.gf.CompositionalPowerSequence;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A260650 G.f. satisfies: A(x)^2 = A( x^2/(1-4*x)^2 ).
 * @author Gregory Morse
 */
public class A260650 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A260650() {
    super(2, 2, new GeneratingFunctionSequence(new long[] {1}, new long[] {1, -8, 16}));
  }
}
