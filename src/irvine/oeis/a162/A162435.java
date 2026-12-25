package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162435 Main diagonal of table A162430.
 * @author Gregory Morse
 */
public class A162435 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162435() {
    super(0, false, Projection.DIAGONAL, 0);
  }
}
