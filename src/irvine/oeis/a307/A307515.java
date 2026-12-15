package irvine.oeis.a307;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307515
 * @author Gregory Morse
 */
public class A307515 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307515() {
    super(false, p -> p.length >= 3 && p[2] >= 3);
  }
}
