package irvine.oeis.a210;

import irvine.math.z.Z;

/**
 * A210762 Triangle read by rows in which row n lists the positive integers smaller than the currently largest number in Recam\u00e1n's sequence A005132 after the n-th stage, but not yet present in Recam\u00e1n's sequence.
 * @author Gregory Morse
 */
public class A210762 extends A210612 {

  private int mPosition = 0;

  /** Construct the sequence. */
  public A210762() {
    super(2);
  }

  @Override
  public Z next() {
    while ((mPosition = missing(mPosition + 1)) < 0) {
      advance();
    }
    return Z.valueOf(mPosition);
  }
}
