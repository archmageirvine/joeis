package irvine.oeis.a275;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A275846
 * @author Gregory Morse
 */
public class A275846 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A275846() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), SHIFT, complement(SHIFT), Recurse.SECOND);
  }
}
