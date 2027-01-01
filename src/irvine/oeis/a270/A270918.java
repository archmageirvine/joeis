package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a163.A163269;

/**
 * A270918 Largest coefficient of (1+x+...+x^n)^(2*n).
 * @author Gregory Morse
 */
public class A270918 extends LambdaSequence {

  /** Construct the sequence. */
  public A270918() {
    super(0, n -> A163269.central(n + 1L, n));
  }
}
