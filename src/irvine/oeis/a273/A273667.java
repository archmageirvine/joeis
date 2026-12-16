package irvine.oeis.a273;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A273667 Permutation of nonnegative integers: a(0) = 0, a(A153880(n)) = A255411(a(n)), a(A273670(n)) = A256450(a(n)).
 * @author Gregory Morse
 */
public class A273667 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273667() {
    super(0, new A153880().skip(1), NO_ONES, complement(NO_ONES), Recurse.BOTH);
  }
}
