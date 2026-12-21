package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A326533 MM-numbers of multiset partitions where each part has a different length.
 * @author Gregory Morse
 */
public class A326533 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A326533() {
    super(p -> Arrays.stream(p).mapToInt(t -> t.length).distinct().count() == p.length);
  }
}
