package irvine.oeis.a240;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A240448 Number of partitions p of n such that (sum of parts with multiplicity 1) &lt; (sum of all other parts).
 * @author Gregory Morse
 */
public class A240448 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A240448() {
    super(0, false, p -> balance(p) < 0);
  }
}
