package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a269.A269389;

/**
 * A270193
 * @author Gregory Morse
 */
public class A270193 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270193() {
    super(1, new A269389().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
