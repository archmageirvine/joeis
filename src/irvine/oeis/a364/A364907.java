package irvine.oeis.a364;

import irvine.oeis.partition.LinearCombinationCounts.Diagonal;
import irvine.oeis.partition.LinearCombinationCounts.Parts;

/**
 * A364907 Number of ways to write n as a nonnegative linear combination of an integer partition of n.
 * @author Gregory Morse
 */
public class A364907 extends Diagonal {

  /** Construct the sequence. */
  public A364907() {
    super(Parts.PARTITION, false);
  }
}
