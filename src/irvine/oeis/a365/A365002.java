package irvine.oeis.a365;

import irvine.oeis.partition.LinearCombinationCounts.Diagonal;
import irvine.oeis.partition.LinearCombinationCounts.Parts;

/**
 * A365002 Number of ways to write n as a nonnegative linear combination of a strict integer partition.
 * @author Gregory Morse
 */
public class A365002 extends Diagonal {

  /** Construct the sequence. */
  public A365002() {
    super(Parts.DISTINCT, true);
  }
}
