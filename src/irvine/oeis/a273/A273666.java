package irvine.oeis.a273;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A273666 Permutation of nonnegative integers: a(0) = 0; after which, a(2n) = A153880(a(n)), a(2n+1) = A273670(a(n)).
 * @author Gregory Morse
 */
public class A273666 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273666() {
    super(0, new A005843().skip(1), SHIFT, complement(SHIFT), Recurse.BOTH);
  }
}
