package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A356734
 * @author Gregory Morse
 */
public class A356734 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A356734() {
    super(false, p -> Arrays.stream(p).anyMatch(v -> !contains(p, v - 1) && !contains(p, v + 1L)));
  }
}
