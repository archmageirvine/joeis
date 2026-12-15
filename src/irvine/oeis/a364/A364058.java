package irvine.oeis.a364;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A364058
 * @author Gregory Morse
 */
public class A364058 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A364058() {
    super(false, p -> (long) p[p.length / 2] + p[(p.length - 1) / 2] > 2);
  }
}
