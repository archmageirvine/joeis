package irvine.oeis.a365;

import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.LinearCombinationCounts;
import irvine.oeis.partition.LinearCombinationCounts.Parts;

/**
 * A365005 Number of ways to write 2 as a nonnegative linear combination of a strict integer partition of n.
 * @author Gregory Morse
 */
public class A365005 extends LambdaSequence {

  private A365005(final LinearCombinationCounts counts) {
    super(0, n -> counts.get(n, 2));
  }

  /** Construct the sequence. */
  public A365005() {
    this(new LinearCombinationCounts(Parts.DISTINCT));
  }
}
