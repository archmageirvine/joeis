package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349157
 * @author Gregory Morse
 */
public class A349157 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349157() {
    super(true, p -> even(p) == alternating(p));
  }
}
