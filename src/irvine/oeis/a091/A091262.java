package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091262 Sum of totient function values of powers of n, as exponent runs from 1 to n.
 * @author Gregory Morse
 */
public class A091262 extends LambdaSequence {

  /** Construct the sequence. */
  public A091262() {
    super(1, n -> n == 1 ? Z.ONE : Z.valueOf(n).pow(n).subtract(1).divide(n - 1).multiply(Functions.PHI.z(n)));
  }
}
