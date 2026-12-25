package irvine.oeis.a226;

import irvine.oeis.gf.SparseTriangularEgfSequence;

/**
 * A226839 E.g.f.: exp( Sum_{n&gt;=1} x^(n*(n+1)/2) / n! ).
 * @author Gregory Morse
 */
public class A226839 extends SparseTriangularEgfSequence {

  /** Construct the sequence. */
  public A226839() {
    super(Kind.FACTORIAL);
  }
}
