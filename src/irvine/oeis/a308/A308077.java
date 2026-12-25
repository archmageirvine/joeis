package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.LambdaSequence;

/**
 * A308077 G.f. A(x) satisfies: A(x) = x - A(x^2) + A(x^3) - A(x^4) + A(x^5) - A(x^6) + ...
 * @author Gregory Morse
 */
public class A308077 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A308077() {
    super(new LambdaSequence(1, n -> n == 1 || (n & 1) == 0 ? Z.ONE : Z.NEG_ONE));
  }
}
