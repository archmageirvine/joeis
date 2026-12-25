package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162431 Row 2 of table A162430.
 * @author Gregory Morse
 */
public class A162431 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162431() {
    super(0, false, Projection.ROW, 2);
  }
}
