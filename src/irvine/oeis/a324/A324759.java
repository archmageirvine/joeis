package irvine.oeis.a324;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A324759 Heinz numbers of integer partitions containing no part &gt; 1 whose prime indices all belong to the partition.
 * @author Gregory Morse
 */
public class A324759 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A324759() {
    super(true, p -> Arrays.stream(p).noneMatch(k -> k > 1 && Arrays.stream(indices(k)).allMatch(v -> contains(p, v))));
  }
}
