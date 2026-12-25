package irvine.oeis.a364;

import irvine.oeis.partition.LinearCombinationCounts.Diagonal;
import irvine.oeis.partition.LinearCombinationCounts.Parts;

/**
 * A364910 Number of integer partitions of 2n whose distinct parts sum to n.
 * @author Gregory Morse
 */
public class A364910 extends Diagonal {

  /** Construct the sequence. */
  public A364910() {
    super(Parts.DISTINCT, false);
  }
}
