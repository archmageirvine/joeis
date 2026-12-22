package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285857 Number of permutations of [n] with six ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285857 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285857() {
    super(6, 6, true);
  }
}
