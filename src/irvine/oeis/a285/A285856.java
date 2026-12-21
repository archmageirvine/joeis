package irvine.oeis.a285;

import irvine.oeis.BlockSizeSequence;

/**
 * A285856 Number of permutations of [n] with five ordered cycles such that equal-sized cycles are ordered with increasing least elements.
 * @author Gregory Morse
 */
public class A285856 extends BlockSizeSequence {

  /** Construct the sequence. */
  public A285856() {
    super(5, 5, true);
  }
}
