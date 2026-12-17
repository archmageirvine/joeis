package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.triangle.EnrichedMultigraphTriangle;

/**
 * A098233 Consider the family of ordinary multigraphs. Sequence gives the triangle read by rows giving coefficients of polynomials arising from enumeration of those multigraphs on n edges.
 * @author Gregory Morse
 */
public class A098233 extends EnrichedMultigraphTriangle {

  /** Construct the sequence. */
  public A098233() {
    super(1, 0, 0, k -> Z.ONE);
  }
}
