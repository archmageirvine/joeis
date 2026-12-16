package irvine.oeis.a373;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A373014 Number of partitions p of n such that max(p) == 1 mod 3.
 * @author Gregory Morse
 */
public class A373014 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A373014() {
    super(0, false, p -> p[0] % 3 == 1);
  }
}
