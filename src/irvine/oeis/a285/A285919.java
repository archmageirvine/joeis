package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285919 Number of ordered set partitions of [n] into four blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285919 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285919() {
    super(4, 4, false);
  }
}
