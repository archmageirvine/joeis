package irvine.oeis.a324;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A324760 Heinz numbers of integer partitions not containing 1 or any part whose prime indices all belong to the partition.
 * @author Gregory Morse
 */
public class A324760 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A324760() {
    super(true, p -> Arrays.stream(p).noneMatch(k -> Arrays.stream(indices(k)).allMatch(v -> contains(p, v))));
  }
}
