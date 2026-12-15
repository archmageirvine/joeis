package irvine.oeis.a262;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a182.A182859;

/**
 * A262691
 * @author Gregory Morse
 */
public class A262691 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A262691() {
    super(1, new A182859().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
