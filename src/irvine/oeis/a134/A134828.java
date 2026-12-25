package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A134828 Numerator of moments of Chebyshev U- (or S-) polynomials.
 * @author Gregory Morse
 */
public class A134828 extends LambdaSequence {

  /** Construct the sequence. */
  public A134828() {
    super(0, n -> (n & 1) == 0 ? new Q(Functions.CATALAN.z(n / 2), Z.ONE.shiftLeft(n)).num() : Z.ZERO);
  }
}
