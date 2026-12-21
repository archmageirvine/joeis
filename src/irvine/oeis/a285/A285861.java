package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285861 Number of permutations of [n] with ten ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285861 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285861() {
    super(10, 10, true);
  }
}
