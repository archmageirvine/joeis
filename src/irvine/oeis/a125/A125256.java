package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125256 Smallest odd prime divisor of n^2 + 1.
 * @author Gregory Morse
 */
public class A125256 extends LambdaSequence {

  /** Construct the sequence. */
  public A125256() {
    super(2, n -> Functions.LPF.z(Z.valueOf(n).square().add(1).shiftRight(n & 1)));
  }
}
