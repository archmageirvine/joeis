package irvine.oeis.a383;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A383920 Smallest m such that sigma(m) &gt;= n*m/2.
 * @author Gregory Morse
 */
public class A383920 extends LambdaSequence {

  /** Construct the sequence. */
  public A383920() {
    super(2, n -> RoughAbundancy.least(0, n, 2, false));
  }
}
