package irvine.oeis.a376;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a013.A013929;

/**
 * A376142 Nonsquarefree numbers whose prime factorization has a maximum exponent that is odd.
 * @author Gregory Morse
 */
public class A376142 extends FilterSequence {

  /** Construct the sequence. */
  public A376142() {
    super(1, new A013929(), n -> (Jaguar.factor(n).maxExponent() & 1) == 1);
  }
}
