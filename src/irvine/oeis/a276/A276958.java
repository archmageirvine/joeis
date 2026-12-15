package irvine.oeis.a276;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A276958
 * @author Gregory Morse
 */
public class A276958 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A276958() {
    super(1, new ComplementSequence(0, new A256450()).skip(1), SHIFT, complement(SHIFT), Recurse.NEITHER);
  }
}
