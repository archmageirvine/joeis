package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a233.A233271;

/**
 * A269392
 * @author Gregory Morse
 */
public class A269392 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269392() {
    super(1, new A005843().skip(1), terms(new A233271().skip(2)), terms(new A269390()), Recurse.BOTH);
  }
}
