package irvine.oeis.a370;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A370148 Expansion of A(x) = [ Sum_{n&gt;=0} (-7)^(n*(n-1)/2) * (1 + (-7)^(2*n+1))/(-6) * x^(n*(n+1)/2) ]^(1/3).
 * @author Gregory Morse
 */
public class A370148 extends RootSequence {

  /** Construct the sequence. */
  public A370148() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.quadraticWeight(k, -7)), 1, 3);
  }
}
