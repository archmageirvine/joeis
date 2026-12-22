package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216321 phi(delta(n)), n &gt;= 1, with phi = A000010 (Euler's totient) and delta = A055034 (degree of minimal polynomials with coefficients given in A187360).
 * @author Gregory Morse
 */
public class A216321 extends LambdaSequence {

  /** Construct the sequence. */
  public A216321() {
    super(1, n -> Functions.PHI.z(new Q(Functions.PHI.z(Z.TWO.multiply(n)), 2).ceiling()));
  }
}
