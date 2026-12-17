package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.triangle.EnrichedMultigraphTriangle;

/**
 * A098288 Consider the family of multigraphs enriched by the species of linear order. Sequence gives the triangle read by rows giving coefficients of polynomials arising from enumeration of those multigraphs on n edges, arcs and loops.
 * @author Gregory Morse
 */
public class A098288 extends EnrichedMultigraphTriangle {

  /** Construct the sequence. */
  public A098288() {
    super(1, 1, 1, Functions.FACTORIAL::z);
  }
}
