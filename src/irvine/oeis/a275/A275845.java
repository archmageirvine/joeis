package irvine.oeis.a275;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A275845 Permutation of natural numbers: a(0) = 0, a(A153880(n)) = A255411(n), a(A273670(n)) = A256450(a(n)).
 * @author Gregory Morse
 */
public class A275845 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A275845() {
    super(0, new A153880().skip(1), NO_ONES, complement(NO_ONES), Recurse.SECOND);
  }
}
