package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A198045 Numbers n for which bigomega(n) divides Fibonacci(n).
 * @author Gregory Morse
 */
public class A198045 extends FilterSequence {

  /** Construct the sequence. */
  public A198045() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> Functions.FIBONACCI.z(n).mod(Functions.BIG_OMEGA.z(n)).equals(Z.valueOf(0)));
  }
}
