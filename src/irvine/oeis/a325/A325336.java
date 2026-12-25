package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.oeis.a001.A001477;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A325336 Triangle read by rows where T(n,k) is the number of integer partitions of n with adjusted frequency depth k whose parts cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325336 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A325336() {
    super(0, new A001477(), n -> FrequencyProfiles.histogram(n.intValueExact(), true));
  }
}
