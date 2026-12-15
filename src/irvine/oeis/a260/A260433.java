package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257803;

/**
 * A260433
 * @author Gregory Morse
 */
public class A260433 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260433() {
    super(1, new A257803().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
