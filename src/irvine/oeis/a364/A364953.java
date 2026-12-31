package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A364953 a(n) = A364952(A005940(1+n)), where A364952 is Dirichlet inverse of A364557, which is M\u00f6bius transform of A005941 [the inverse permutation of A005940].
 * @author Gregory Morse
 */
public class A364953 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A364953() {
    super(0, new DirichletInverseFunction(d -> Z.ONE.shiftLeft(Functions.PRIME_PI.l(Functions.GPF.z(d)) - 1 + Functions.BIG_OMEGA.l(d) - Functions.OMEGA.l(d))), new A005940());
  }
}
