package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.LambdaSequence;

/**
 * A308076 G.f. A(x) satisfies: A(x) = x + 2*A(x^2) + 4*A(x^3) + 8*A(x^4) + ... + 2^(k-1)*A(x^k) + ...
 * @author Gregory Morse
 */
public class A308076 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A308076() {
    super(new LambdaSequence(1, n -> n == 1 ? Z.ONE : Z.NEG_ONE.shiftLeft(n - 1)));
  }
}
