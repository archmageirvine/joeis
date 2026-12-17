package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.oeis.triangle.EnrichedMultigraphTriangle;

/**
 * A098346 Consider the family of multigraphs enriched by the species of partitions. Sequence gives the triangle read by rows giving coefficients of polynomials arising from enumeration of those multigraphs on n edges of 5 different colors.
 * @author Gregory Morse
 */
public class A098346 extends EnrichedMultigraphTriangle {

  /** Construct the sequence. */
  public A098346() {
    super(5, 0, 0, Functions.BELL::z);
  }
}
