package irvine.oeis.a354;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A354235
 * @author Gregory Morse
 */
public class A354235 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A354235() {
    super(false, p -> Arrays.stream(p).anyMatch(v -> v % 3 == 0));
  }
}
