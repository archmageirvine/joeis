package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.triangle.EnrichedMultigraphTriangle;

/**
 * A098283 Consider the family of multigraphs enriched by the species of cycles. Sequence gives the triangle read by rows giving coefficients of polynomials arising from enumeration of those multigraphs on n edges.
 * @author Gregory Morse
 */
public class A098283 extends EnrichedMultigraphTriangle {

  /** Construct the sequence. */
  public A098283() {
    super(1, 0, 0, k -> Functions.FACTORIAL.z(k - 1));
  }
}
