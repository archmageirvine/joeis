package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325097
 * @author Gregory Morse
 */
public class A325097 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325097() {
    super(true, p -> Arrays.stream(p).distinct().sum() == Arrays.stream(p).reduce(0, (a, b) -> a | b));
  }
}
