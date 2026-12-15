package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;

/**
 * A269401
 * @author Gregory Morse
 */
public class A269401 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269401() {
    super(1, new A179016().skip(2), EVEN, ODD, Recurse.BOTH);
  }
}
