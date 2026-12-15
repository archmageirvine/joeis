package irvine.oeis.a322;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A322014
 * @author Gregory Morse
 */
public class A322014 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A322014() {
    super(true, p -> (even(p) & 1) == 0);
  }
}
