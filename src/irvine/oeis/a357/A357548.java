package irvine.oeis.a357;

import irvine.oeis.gf.CompositionalPowerSequence;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A357548 a(n) = coefficient of x^n in A(x) where A(x)^2 = A( x^2/(1 - 4*x - 8*x^2) ).
 * @author Gregory Morse
 */
public class A357548 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A357548() {
    super(2, 2, new GeneratingFunctionSequence(new long[] {1}, new long[] {1, -4, -8}));
  }
}
