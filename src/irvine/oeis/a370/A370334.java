package irvine.oeis.a370;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A370334 Expansion of [ Sum_{n&gt;=0} 11^(n*(n-1)/2) * (1 + 11^(2*n+1))/12 * x^(n*(n+1)/2) ]^(1/3).
 * @author Gregory Morse
 */
public class A370334 extends RootSequence {

  /** Construct the sequence. */
  public A370334() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.quadraticWeight(k, 11)), 1, 3);
  }
}
