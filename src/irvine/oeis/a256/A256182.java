package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A256182 G.f. A(x) satisfies: 1/A(x)^3 = Sum_{n&gt;=0} (-1)^n * (1-7*n) * (-x)^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A256182 extends RootSequence {

  /** Construct the sequence. */
  public A256182() {
    super(0, new TriangularSupportSequence(1, k -> Z.valueOf(1 - 7L * k).multiply(((k + TriangularSupportSequence.triangularParity(k)) & 1) == 0 ? 1 : -1)), -1, 3);
  }
}
