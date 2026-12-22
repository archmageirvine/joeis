package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285918 Number of ordered set partitions of [n] into three blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285918 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285918() {
    super(3, 3, false);
  }
}
