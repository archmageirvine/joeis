package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A358419 Least number k coprime to 2, 3, 5, and 7 such that sigma(k)/k &gt;= n.
 * @author Georg Fischer
 */
public class A358419 extends LambdaSequence {

  /** Construct the sequence. */
  public A358419() {
    super(1, n -> RoughAbundancy.least(4, n, false));
  }
}
