package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A269168
 * @author Gregory Morse
 */
public class A269168 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269168() {
    super(1, new A005843().skip(1), new A269160()::a, terms(new A269164().skip(1)), Recurse.BOTH);
  }
}
