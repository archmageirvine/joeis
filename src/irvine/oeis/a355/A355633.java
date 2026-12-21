package irvine.oeis.a355;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.SubstringDivisorTriangle;

/**
 * A355633 a(n) is the sum of the divisors of n whose binary expansions appear as substrings in the binary expansion of n.
 * @author Gregory Morse
 */
public class A355633 extends LambdaSequence {

  /** Construct the sequence. */
  public A355633() {
    super(1, n -> SubstringDivisorTriangle.sum(n, 2));
  }
}
