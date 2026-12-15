package irvine.oeis.a267;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a080.A080148;

/**
 * A267105
 * @author Gregory Morse
 */
public class A267105 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A267105() {
    super(1, new A080148(), EVEN, ODD, Recurse.BOTH);
  }
}
