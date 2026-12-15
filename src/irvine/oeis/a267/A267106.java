package irvine.oeis.a267;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a080.A080147;
import irvine.oeis.a080.A080148;

/**
 * A267106
 * @author Gregory Morse
 */
public class A267106 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A267106() {
    super(1, new A005843().skip(1), terms(new A080148()), terms(new A080147()), Recurse.BOTH);
  }
}
