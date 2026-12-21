package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285924 Number of ordered set partitions of [n] into nine blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285924 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285924() {
    super(9, 9, false);
  }
}
