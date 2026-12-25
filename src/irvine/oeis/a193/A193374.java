package irvine.oeis.a193;

import irvine.oeis.gf.SparseTriangularEgfSequence;

/**
 * A193374 E.g.f.: A(x) = exp( Sum_{n&gt;=1} x^(n*(n+1)/2) / (n*(n+1)/2) ).
 * @author Gregory Morse
 */
public class A193374 extends SparseTriangularEgfSequence {

  /** Construct the sequence. */
  public A193374() {
    super(Kind.CYCLE);
  }
}
