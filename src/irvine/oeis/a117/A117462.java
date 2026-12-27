package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A117462 The number of doubling steps of SOD(n) to exceed or equal n.
 * @author Gregory Morse
 */
public class A117462 extends LambdaSequence {

  /** Construct the sequence. */
  public A117462() {
    super(1, n -> Z.valueOf(Math.max(1, Z.valueOf((n - 1) / Functions.DIGIT_SUM.l(n)).bitLength())));
  }
}
