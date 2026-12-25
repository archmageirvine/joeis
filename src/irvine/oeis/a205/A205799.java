package irvine.oeis.a205;

import irvine.oeis.gf.SparseTriangularEgfSequence;

/**
 * A205799 E.g.f.: exp( Sum_{n&gt;=1} x^(n*(n+1)/2) / (n*(n+1)/2)! ).
 * @author Gregory Morse
 */
public class A205799 extends SparseTriangularEgfSequence {

  /** Construct the sequence. */
  public A205799() {
    super(Kind.SET);
  }
}
