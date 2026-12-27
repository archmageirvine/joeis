package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.oeis.gf.SignedSumSequence;

/**
 * A292699 Number of solutions to 5 +- 11 +- 17 +- 23 +- ... +- prime(4*n+1) = 0.
 * @author Gregory Morse
 */
public class A292699 extends SignedSumSequence {

  /** Construct the sequence. */
  public A292699() {
    super(1, k -> Functions.PRIME.i(2 * k + 1), 2, true, n -> 0);
  }
}
