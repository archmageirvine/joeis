package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A256183 G.f. A(x) satisfies: 1/A(x)^3 = Sum_{n&gt;=0} (-1)^n * (11*n+1) * x^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A256183 extends RootSequence {

  /** Construct the sequence. */
  public A256183() {
    super(0, new TriangularSupportSequence(1, k -> Z.valueOf(11L * k + 1).multiply((k & 1) == 0 ? 1 : -1)), -1, 3);
  }
}
