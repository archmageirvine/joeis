package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162427 Row 4 of table A162424.
 * @author Gregory Morse
 */
public class A162427 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162427() {
    super(0, true, Projection.ROW, 4);
  }
}
