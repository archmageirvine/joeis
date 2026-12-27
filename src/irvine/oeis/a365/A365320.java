package irvine.oeis.a365;

import irvine.oeis.LambdaSequence;
import irvine.oeis.NonnegativeCombinations;

/**
 * A365320 Number of pairs of distinct positive integers &lt;= n that cannot be linearly combined with nonnegative coefficients to obtain n.
 * @author Gregory Morse
 */
public class A365320 extends LambdaSequence {

  /** Construct the sequence. */
  public A365320() {
    super(0, n -> NonnegativeCombinations.avoiding(Math.toIntExact(n), Math.toIntExact(n), 2));
  }
}
