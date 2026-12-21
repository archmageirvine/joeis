package irvine.oeis.a382;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A382304 MM-numbers of multiset partitions into sets with a common sum.
 * @author Gregory Morse
 */
public class A382304 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A382304() {
    super(p -> Arrays.stream(p).allMatch(t -> distinct(t))
      && Arrays.stream(p).mapToLong(t -> sum(t)).distinct().count() == 1);
  }
}
