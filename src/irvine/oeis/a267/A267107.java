package irvine.oeis.a267;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a080.A080147;
import irvine.oeis.a080.A080148;

/**
 * A267107
 * @author Gregory Morse
 */
public class A267107 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A267107() {
    super(1, new A080147(), terms(new A080148()), terms(new A080147()), Recurse.BOTH);
  }
}
