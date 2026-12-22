package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285923 Number of ordered set partitions of [n] into eight blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285923 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285923() {
    super(8, 8, false);
  }
}
