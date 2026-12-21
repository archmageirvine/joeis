package irvine.oeis.a324;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A324761 Heinz numbers of integer partitions not containing 1 or any prime indices of the parts.
 * @author Gregory Morse
 */
public class A324761 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A324761() {
    super(true, p -> p[p.length - 1] > 1 && Arrays.stream(p).noneMatch(k -> Arrays.stream(indices(k)).anyMatch(v -> contains(p, v))));
  }
}
