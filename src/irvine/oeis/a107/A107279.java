package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107279 a(n) = 1 if n is an odd prime, a(n) = 2 if n is a nonzero even number, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A107279 extends LambdaSequence {

  /** Construct the sequence. */
  public A107279() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : (Z.valueOf(n).isEven() ? Z.TWO : (Z.valueOf(n).isProbablePrime() ? Z.ONE : Z.ZERO)));
  }
}
