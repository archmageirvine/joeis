package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A380375 Delete all 0's from n, then replace each remaining digit k of n by A000005(k).
 * @author Gregory Morse
 */
public class A380375 extends LambdaSequence {

  /** Construct the sequence. */
  public A380375() {
    super(1, n -> DigitEdits.mapDecimal(n, d -> d == 0 ? "" : Functions.SIGMA0.z(d).toString()));
  }
}
