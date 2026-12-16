package irvine.oeis.a275;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A275848 Permutation of natural numbers: a(0) = 0, a(A255411(n)) = A153880(a(n)), a(A256450(n)) = A273670(n).
 * @author Gregory Morse
 */
public class A275848 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A275848() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), SHIFT, complement(SHIFT), Recurse.FIRST);
  }
}
