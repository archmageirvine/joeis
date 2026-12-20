package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A358418 Least number k coprime to 2, 3, and 5 such that sigma(k)/k &gt;= n.
 * @author Georg Fischer
 */
public class A358418 extends LambdaSequence {

  /** Construct the sequence. */
  public A358418() {
    super(1, n -> RoughAbundancy.least(3, n, false));
  }
}
