package irvine.oeis.a364;

import irvine.oeis.partition.LinearCombinationCounts.Diagonal;
import irvine.oeis.partition.LinearCombinationCounts.Parts;

/**
 * A364908 Number of ways to write n as a nonnegative linear combination of an integer composition of n.
 * @author Gregory Morse
 */
public class A364908 extends Diagonal {

  /** Construct the sequence. */
  public A364908() {
    super(Parts.COMPOSITION, false);
  }
}
