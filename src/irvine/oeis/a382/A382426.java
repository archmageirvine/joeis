package irvine.oeis.a382;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A382426 MM-numbers of sets of constant multisets with distinct sums.
 * @author Gregory Morse
 */
public class A382426 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A382426() {
    super(p -> Arrays.stream(p).allMatch(t -> t.length < 2 || t[0] == t[t.length - 1])
      && Arrays.stream(p).mapToLong(t -> sum(t)).distinct().count() == p.length);
  }
}
