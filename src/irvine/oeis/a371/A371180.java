package irvine.oeis.a371;

import irvine.oeis.PartitionStatisticsSequence;
import irvine.oeis.a370.A370820;

/**
 * A371180 Number of strict integer partitions of n with fewer parts than distinct divisors of parts.
 * @author Gregory Morse
 */
public class A371180 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A371180() {
    super(0, false, p -> strict(p) && p.length < A370820.count(p));
  }
}
