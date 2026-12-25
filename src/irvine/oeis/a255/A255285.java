package irvine.oeis.a255;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a253.A253091;

/**
 * A255285 List of ternary words obtained by expanding (2+x)^n mod 3 and reading the coefficients starting with the constant term.
 * @author Gregory Morse
 */
public class A255285 extends LambdaSequence {

  /** Construct the sequence. */
  public A255285() {
    super(0, n -> A253091.encode(n, 10, true));
  }
}
