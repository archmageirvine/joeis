package irvine.oeis.a276;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A276957
 * @author Gregory Morse
 */
public class A276957 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A276957() {
    super(1, new A153880().skip(1), NO_ONES, complement(NO_ONES), Recurse.NEITHER);
  }
}
