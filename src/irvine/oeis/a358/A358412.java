package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A358412 Least number k coprime to 2 and 3 such that sigma(k)/k &gt;= n.
 * @author Georg Fischer
 */
public class A358412 extends LambdaSequence {

  /** Construct the sequence. */
  public A358412() {
    super(1, n -> RoughAbundancy.least(2, n, false));
  }
}
