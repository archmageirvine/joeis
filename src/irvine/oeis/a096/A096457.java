package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096457 If n is prime replace n with the next prime.
 * @author Gregory Morse
 */
public class A096457 extends LambdaSequence {

  /** Construct the sequence. */
  public A096457() {
    super(1, n ->
      Z.valueOf(n).abs().isProbablePrime() ? Functions.NEXT_PRIME.z(Z.valueOf(n)) : Z.valueOf(n));
  }
}
