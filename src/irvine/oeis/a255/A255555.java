package irvine.oeis.a255;

import irvine.oeis.triangle.IteratedDispersion;

/**
 * A255555 Square array A(row,col) read by downwards antidiagonals: A(1,1) = 1, A(row,1) = A055938(row-1), and for col &gt; 1, A(row,col) = A005187(1+A(row,col-1)).
 * @author Gregory Morse
 */
public class A255555 extends IteratedDispersion {

  /** Construct the sequence. */
  public A255555() {
    super(IteratedDispersion::binaryStep, false);
  }
}
