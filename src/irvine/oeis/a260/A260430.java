package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257803;
import irvine.oeis.a257.A257804;

/**
 * A260430
 * @author Gregory Morse
 */
public class A260430 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260430() {
    super(1, new A257803().skip(1), terms(new A257804().skip(1)), terms(new A257803().skip(1)), Recurse.BOTH);
  }
}
