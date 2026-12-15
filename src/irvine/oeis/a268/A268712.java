package irvine.oeis.a268;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A268712
 * @author Gregory Morse
 */
public class A268712 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A268712() {
    super(1, new A005843().skip(1), terms(new A268677()), terms(new A268678().skip(2)), Recurse.BOTH);
  }
}
