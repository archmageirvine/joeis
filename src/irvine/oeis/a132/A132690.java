package irvine.oeis.a132;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A132690 Triangle T, read by rows, where row n+1 of T = row n of T^(-n) with appended '1' for n&gt;=0 with T(0,0)=1.
 * T(0,0)=1.
 * @author Gregory Morse
 */
public class A132690 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A132690() {
    super(n -> 1L - n, false, false);
  }
}
