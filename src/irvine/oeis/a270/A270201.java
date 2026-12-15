package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;

/**
 * A270201
 * @author Gregory Morse
 */
public class A270201 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270201() {
    super(1, new A270189().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
