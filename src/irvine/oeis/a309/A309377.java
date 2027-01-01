package irvine.oeis.a309;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309377 a(n) is the product of the divisors of n^n (A000312).
 * @author Gregory Morse
 */
public class A309377 extends LambdaSequence {

  /** Construct the sequence. */
  public A309377() {
    super(0, n -> n == 0 ? Z.ONE : Jaguar.factor(Z.valueOf(n).pow(n)).pod());
  }
}
