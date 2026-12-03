package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A121427 Main diagonal of rectangular table A121426.
 * @author Gregory Morse
 */
public class A121427 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A121427() {
    super(0, new A121412(), 1, 1);
  }
}
