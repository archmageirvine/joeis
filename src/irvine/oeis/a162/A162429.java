package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162429 Main diagonal of table A162424.
 * @author Gregory Morse
 */
public class A162429 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162429() {
    super(0, true, Projection.DIAGONAL, 0);
  }
}
