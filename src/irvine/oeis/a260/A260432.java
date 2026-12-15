package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a257.A257803;
import irvine.oeis.a257.A257804;

/**
 * A260432
 * @author Gregory Morse
 */
public class A260432 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260432() {
    super(1, new A005843().skip(1), terms(new A257804().skip(1)), terms(new A257803().skip(1)), Recurse.BOTH);
  }
}
