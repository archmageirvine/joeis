package irvine.oeis.a355;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.SubstringDivisorTriangle;

/**
 * A355620 a(n) is the sum of the divisors of n whose decimal expansions appear as substrings in the decimal expansion of n.
 * @author Gregory Morse
 */
public class A355620 extends LambdaSequence {

  /** Construct the sequence. */
  public A355620() {
    super(1, n -> SubstringDivisorTriangle.sum(n, 10));
  }
}
