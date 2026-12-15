package irvine.oeis.a273;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A273666
 * @author Gregory Morse
 */
public class A273666 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273666() {
    super(0, new A005843().skip(1), SHIFT, complement(SHIFT), Recurse.BOTH);
  }
}
