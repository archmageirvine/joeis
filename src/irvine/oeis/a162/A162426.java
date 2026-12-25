package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162426 Row 3 of table A162424.
 * @author Gregory Morse
 */
public class A162426 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162426() {
    super(0, true, Projection.ROW, 3);
  }
}
