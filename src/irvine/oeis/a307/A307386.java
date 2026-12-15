package irvine.oeis.a307;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307386
 * @author Gregory Morse
 */
public class A307386 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307386() {
    super(false, p -> p.length >= 3 && p[2] >= 3 && (p.length == 3 || p[3] < 4));
  }
}
