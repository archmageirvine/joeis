package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285854 Number of permutations of [n] with three ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285854 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285854() {
    super(3, 3, true);
  }
}
