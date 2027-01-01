package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A096491 a(n) = sqrt(n) of n if n is a perfect square, otherwise a(n) = largest term in period of continued fraction expansion of square root of n.
 * @author Gregory Morse
 */
public class A096491 extends LambdaSequence {

  /** Construct the sequence. */
  public A096491() {
    super(1, n -> {
      final long r = Functions.SQRT.l(n);
      return Z.valueOf(r * r == n ? r : 2 * r);
    });
  }
}
