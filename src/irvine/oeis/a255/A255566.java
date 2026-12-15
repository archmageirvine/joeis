package irvine.oeis.a255;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A255566
 * @author Gregory Morse
 */
public class A255566 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A255566() {
    super(0, new A005843().skip(1), NO_ONES, complement(NO_ONES), Recurse.BOTH);
  }
}
