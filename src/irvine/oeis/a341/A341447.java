package irvine.oeis.a341;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A341447
 * @author Gregory Morse
 */
public class A341447 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A341447() {
    super(false, p -> even(p) == 1 && (p[p.length - 1] & 1) == 0);
  }
}
