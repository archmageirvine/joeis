package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A121425 Main diagonal of rectangular table A121424.
 * @author Gregory Morse
 */
public class A121425 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A121425() {
    super(0, new A121412(), 0, 1);
  }
}
