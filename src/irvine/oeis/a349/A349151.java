package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349151
 * @author Gregory Morse
 */
public class A349151 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349151() {
    super(true, p -> alternating(p) <= 1);
  }
}
