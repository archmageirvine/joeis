package irvine.oeis.a273;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A273668
 * @author Gregory Morse
 */
public class A273668 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273668() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), SHIFT, complement(SHIFT), Recurse.BOTH);
  }
}
