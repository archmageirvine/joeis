package irvine.oeis.a343;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A343339 Numbers with no prime index dividing all the other prime indices, but with a prime index divisible by all the other prime indices.
 * @author Gregory Morse
 */
public class A343339 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A343339() {
    super(false, p -> {
      final boolean min = Arrays.stream(p).allMatch(v -> v % p[p.length - 1] == 0);
      final boolean max = Arrays.stream(p).allMatch(v -> p[0] % v == 0);
      return !min && max;
    });
  }
}
