package irvine.oeis.a134;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A134716 a(n) = least number m such that sigma(m)/m &gt; n, where sigma(m) = sum of divisors of m.
 * @author Gregory Morse
 */
public class A134716 extends LambdaSequence {

  /** Construct the sequence. */
  public A134716() {
    super(0, n -> RoughAbundancy.least(0, n, true));
  }
}
