package irvine.oeis.a257;

import irvine.math.Comparators;
import irvine.oeis.OrderedPartitionProfile;

/**
 * A257468 Triangle read by rows in which the n-th row lists the multinomials A036038 for all partitions of 2n with only even parts in Abramowitz-Stegun ordering.
 * @author Gregory Morse
 */
public class A257468 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A257468() {
    super(1, Comparators.ABRAHAM_STEGUN, false, p -> evenMultinomial(p, false));
  }
}
