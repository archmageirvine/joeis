package irvine.oeis.a257;

import irvine.math.Comparators;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A257490 Irregular triangle read by rows in which the n-th row lists multinomials (A036040) for partitions of 2n which have only even parts in Abramowitz-Stegun ordering.
 * @author Gregory Morse
 */
public class A257490 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A257490() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> evenMultinomial(p, true));
  }
}
