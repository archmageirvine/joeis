package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285920 Number of ordered set partitions of [n] into five blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285920 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285920() {
    super(5, 5, false);
  }
}
