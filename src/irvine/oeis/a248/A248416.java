package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A248416 Rectangular array by antidiagonals:  for n &gt;= 0, row n gives the positions in the Thue-Morse sequence A010059 at which the first 2^n terms occur.
 * @author Gregory Morse
 */
public class A248416 extends Triangle {

  /** Construct the sequence. */
  public A248416() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Every occurrence of 0110 starts at an even position; desubstitute
    // until the desired prefix is either 0 or 01.
    int remaining = n - k;
    for (long j = 0; ; ++j) {
      if (Functions.THUE_MORSE.i(j) == 0 && (k == 0 || Functions.THUE_MORSE.i(j + 1) == 1) && remaining-- == 0) {
        return Z.valueOf(j).shiftLeft(Math.max(0, k - 1)).add(1);
      }
    }
  }
}
