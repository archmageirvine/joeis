package irvine.oeis.a255;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A255566 a(0) = 0; after which, a(2n) = A255411(a(n)), a(2n+1) = A256450(a(n)).
 * @author Gregory Morse
 */
public class A255566 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A255566() {
    super(0, new A005843().skip(1), NO_ONES, complement(NO_ONES), Recurse.BOTH);
  }
}
