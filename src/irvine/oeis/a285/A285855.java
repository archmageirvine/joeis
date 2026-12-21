package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285855 Number of permutations of [n] with four ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285855 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285855() {
    super(4, 4, true);
  }
}
