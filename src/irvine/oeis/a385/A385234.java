package irvine.oeis.a385;

import irvine.oeis.a002.A002144;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A385234 a(n) is the number of partitions of n into primes of the form 4*k + 1.
 * @author Sean A. Irvine
 */
public class A385234 extends PartSizePartitions {

  /** Construct the sequence. */
  public A385234() {
    super(0, new A002144());
  }
}
