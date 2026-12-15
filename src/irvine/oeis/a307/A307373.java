package irvine.oeis.a307;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307373
 * @author Gregory Morse
 */
public class A307373 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307373() {
    super(false, p -> p.length >= 3 && p[2] == 2);
  }
}
