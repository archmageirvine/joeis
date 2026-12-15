package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a233.A233271;

/**
 * A269391
 * @author Gregory Morse
 */
public class A269391 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269391() {
    super(1, new A233271().skip(2), EVEN, ODD, Recurse.BOTH);
  }
}
