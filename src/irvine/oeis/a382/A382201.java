package irvine.oeis.a382;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A382201 MM-numbers of sets of sets with distinct sums.
 * @author Gregory Morse
 */
public class A382201 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A382201() {
    super(p -> Arrays.stream(p).allMatch(t -> distinct(t))
      && Arrays.stream(p).mapToLong(t -> sum(t)).distinct().count() == p.length);
  }
}
