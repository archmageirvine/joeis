package irvine.oeis.a326;

import java.util.Arrays;

import irvine.oeis.MultisetPartitionNumbers;

/**
 * A326536 MM-numbers of multiset partitions where every part has the same average.
 * @author Gregory Morse
 */
public class A326536 extends MultisetPartitionNumbers {

  /** Construct the sequence. */
  public A326536() {
    super(p -> Arrays.stream(p).map(t -> mean(t)).distinct().count() == 1);
  }
}
