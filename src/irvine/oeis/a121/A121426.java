package irvine.oeis.a121;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A121426 Rectangular table, read by antidiagonals, where row n is equal to column 1 of matrix power A121412^(n+1) for n&gt;=0.
 * for n&gt;=0.
 * @author Gregory Morse
 */
public class A121426 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A121426() {
    super(new A121412(), 1, 1, false);
  }
}
