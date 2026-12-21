package irvine.oeis.a338;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A338910 Numbers of the form prime(x) * prime(y) where x and y are both odd.
 * @author Gregory Morse
 */
public class A338910 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A338910() {
    super(false, p -> p.length == 2 && (p[0] & p[1] & 1) != 0);
  }
}
