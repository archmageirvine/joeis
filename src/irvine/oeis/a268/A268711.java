package irvine.oeis.a268;

import irvine.oeis.RecursiveRankPermutation;

/**
 * A268711
 * @author Gregory Morse
 */
public class A268711 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A268711() {
    super(1, new A268677(), EVEN, ODD, Recurse.BOTH);
  }
}
