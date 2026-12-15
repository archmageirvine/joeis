package irvine.oeis.a255;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A255565
 * @author Gregory Morse
 */
public class A255565 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A255565() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
