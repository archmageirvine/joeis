package irvine.oeis.a193;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A193237 Expansion of g.f.:  ( Sum_{n&gt;=0} (2*n+1)*3^n*(-x)^(n*(n+1)/2) )^(-1/3).
 * @author Gregory Morse
 */
public class A193237 extends RootSequence {

  /** Construct the sequence. */
  public A193237() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 3, true)), -1, 3);
  }
}
