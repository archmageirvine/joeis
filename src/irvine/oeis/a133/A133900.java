package irvine.oeis.a133;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a349.A349593;

/**
 * A133900
 * @author Gregory Morse
 */
public class A133900 extends LambdaSequence {

  /** Construct the sequence. */
  public A133900() {
    super(1, n -> A349593.period(n, n));
  }
}
