package irvine.oeis.a121;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A121412 Triangular matrix T, read by rows, where row n of T equals row (n-1) of T^(n+1) with an appended '1'.
 * @author Gregory Morse
 */
public class A121412 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A121412() {
    super(n -> n + 1L, false, false);
  }
}
