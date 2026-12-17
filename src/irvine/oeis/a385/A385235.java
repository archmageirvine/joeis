package irvine.oeis.a385;

import irvine.oeis.a002.A002145;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A385235 a(n) is the number of partitions of n into primes of the form 4*k + 3.
 * @author Sean A. Irvine
 */
public class A385235 extends PartSizePartitions {

  /** Construct the sequence. */
  public A385235() {
    super(0, new A002145());
  }
}
