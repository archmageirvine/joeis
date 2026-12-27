package irvine.oeis.a356;

import irvine.oeis.triangle.ExpulsionArrayDiagonal;

/**
 * A356026 Main diagonal of right-and-left variant of Kimberling expulsion array, A007063.
 * @author Gregory Morse
 */
public class A356026 extends ExpulsionArrayDiagonal {

  /** Construct the sequence. */
  public A356026() {
    super(true, true, false);
  }
}
