package irvine.oeis.a249;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A249456 Decimal expansion of a constant appearing in the expression of the asymptotic expected volume V(d) of the convex hull of uniformly selected n(d) points in the interior of a d-dimensional unit cube.
 * @author Gregory Morse
 */
public class A249456 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A249456() {
    super(1, CR.PI.multiply(2).divide(CR.GAMMA.add(CR.HALF).exp()));
  }
}
