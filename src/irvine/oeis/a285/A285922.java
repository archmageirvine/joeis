package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285922 Number of ordered set partitions of [n] into seven blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285922 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285922() {
    super(7, 7, false);
  }
}
