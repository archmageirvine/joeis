package irvine.oeis.a275;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A275848
 * @author Gregory Morse
 */
public class A275848 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A275848() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), SHIFT, complement(SHIFT), Recurse.FIRST);
  }
}
