package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A121428 Rectangular table, read by antidiagonals, where row n is equal to column 2 of matrix power A121412^(n+1) for n&gt;=0.
 * for n&gt;=0.
 * @author Gregory Morse
 */
public class A121428 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A121428() {
    super(new A121412(), 2, 1, false);
  }
}
