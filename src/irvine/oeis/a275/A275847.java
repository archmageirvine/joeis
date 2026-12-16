package irvine.oeis.a275;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A275847 Permutation of natural numbers: a(0) = 0, a(A153880(n)) = A255411(a(n)), a(A273670(n)) = A256450(n).
 * @author Gregory Morse
 */
public class A275847 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A275847() {
    super(0, new A153880().skip(1), NO_ONES, complement(NO_ONES), Recurse.FIRST);
  }
}
