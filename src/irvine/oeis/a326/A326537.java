package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A326537 MM-numbers of multiset partitions where each part has a different average.
 * @author Gregory Morse
 */
public class A326537 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A326537() {
    super(p -> Arrays.stream(p).map(t -> mean(t)).distinct().count() == p.length);
  }
}
