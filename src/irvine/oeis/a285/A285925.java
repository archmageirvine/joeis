package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285925 Number of ordered set partitions of [n] into ten blocks such that equal-sized blocks are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285925 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285925() {
    super(10, 10, false);
  }
}
