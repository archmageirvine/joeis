package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.triangle.EnrichedMultigraphTriangle;

/**
 * A098362 Consider the family of multigraphs enriched by the species of partitions. Sequence gives the triangle read by rows giving coefficients of polynomials arising from enumeration of those multigraphs on n arcs of 7 different colors.
 * @author Gregory Morse
 */
public class A098362 extends EnrichedMultigraphTriangle {

  /** Construct the sequence. */
  public A098362() {
    super(0, 7, 0, Functions.BELL::z);
  }
}
