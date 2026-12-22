package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A259175 a(n) = 1 if n prime, otherwise prime(n).
 * @author Gregory Morse
 */
public class A259175 extends LambdaSequence {

  /** Construct the sequence. */
  public A259175() {
    super(1, n -> Z.valueOf(n).abs().isProbablePrime() ? Z.ONE : Functions.PRIME.z(n));
  }
}
