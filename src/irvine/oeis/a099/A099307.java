package irvine.oeis.a099;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099307 Least k such that the k-th arithmetic derivative of n is zero, or 0 if no k exists.
 * @author Gregory Morse
 */
public class A099307 extends LambdaSequence {

  /** Construct the sequence. */
  public A099307() {
    super(1, n -> Z.valueOf(Math.max(0, new ArithmeticDerivativeOrbit(Z.valueOf(n)).signedSteps())));
  }
}
