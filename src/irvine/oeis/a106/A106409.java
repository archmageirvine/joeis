package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A106409 n XOR (greatest proper divisor of n).
 * @author Gregory Morse
 */
public class A106409 extends LambdaSequence {

  /** Construct the sequence. */
  public A106409() {
    super(1, n -> n == 1 ? Z.ZERO : Z.valueOf(n ^ (n / Functions.LPF.l(n))));
  }
}
