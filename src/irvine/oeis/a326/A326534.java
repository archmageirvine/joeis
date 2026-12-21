package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A326534 MM-numbers of multiset partitions where every part has the same sum.
 * @author Gregory Morse
 */
public class A326534 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A326534() {
    super(p -> Arrays.stream(p).mapToLong(t -> sum(t)).distinct().count() == 1);
  }
}
