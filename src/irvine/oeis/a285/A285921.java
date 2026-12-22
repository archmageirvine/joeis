package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285921 Number of ordered set partitions of [n] into six blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285921 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285921() {
    super(6, 6, false);
  }
}
