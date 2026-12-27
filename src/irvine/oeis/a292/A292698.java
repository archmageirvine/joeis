package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.oeis.gf.SignedSumSequence;

/**
 * A292698 Number of solutions to 3 +- 7 +- 13 +- 19 +- ... +- prime(4*n) = 0.
 * @author Gregory Morse
 */
public class A292698 extends SignedSumSequence {

  /** Construct the sequence. */
  public A292698() {
    super(1, k -> Functions.PRIME.i(2 * k), 2, true, n -> 0);
  }
}
