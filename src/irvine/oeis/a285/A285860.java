package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285860 Number of permutations of [n] with nine ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285860 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285860() {
    super(9, 9, true);
  }
}
