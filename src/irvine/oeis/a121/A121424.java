package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A121424 Rectangular table, read by antidiagonals, where row n is equal to column 0 of matrix power A121412^(n+1) for n&gt;=0.
 * for n&gt;=0.
 * @author Gregory Morse
 */
public class A121424 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A121424() {
    super(new A121412(), 0, 1, false);
  }
}
