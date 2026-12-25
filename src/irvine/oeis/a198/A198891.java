package irvine.oeis.a198;

import irvine.oeis.gf.SparseTriangularEgfSequence;

/**
 * A198891 Expansion of e.g.f. 1 / [ Sum_{n&gt;=0} (-x)^(n*(n+1)/2) / (n*(n+1)/2)! ].
 * @author Gregory Morse
 */
public class A198891 extends SparseTriangularEgfSequence {

  /** Construct the sequence. */
  public A198891() {
    super(Kind.RECIPROCAL);
  }
}
