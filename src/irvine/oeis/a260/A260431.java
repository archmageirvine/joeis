package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257804;

/**
 * A260431
 * @author Gregory Morse
 */
public class A260431 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260431() {
    super(1, new A257804().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
