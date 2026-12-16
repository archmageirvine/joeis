package irvine.oeis.a373;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A373015 Number of partitions p of n such that max(p) == 2 mod 3.
 * @author Gregory Morse
 */
public class A373015 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A373015() {
    super(0, false, p -> p[0] % 3 == 2);
  }
}
