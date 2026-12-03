package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A121429 Main diagonal of rectangular table A121428.
 * @author Gregory Morse
 */
public class A121429 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A121429() {
    super(0, new A121412(), 2, 1);
  }
}
