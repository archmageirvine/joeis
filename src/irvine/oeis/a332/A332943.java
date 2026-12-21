package irvine.oeis.a332;

import irvine.oeis.BlockSizeSequence;

/**
 * A332943 Number of entries in the third blocks of all set partitions of [n] when blocks are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332943 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A332943() {
    super(3, true, 3);
  }
}
