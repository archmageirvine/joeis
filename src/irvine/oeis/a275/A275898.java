package irvine.oeis.a275;

import irvine.math.z.Z;

/**
 * A275898 Read the infinite chessboard underlying A065188 by successive antidiagonals and record when the queens are encountered. Here the rows and columns are indexed starting at 1 (as in A065188).
 * @author Gregory Morse
 */
public class A275898 extends A275897 {

  @Override
  protected Z value(final long x, final long y) {
    return super.value(x, y).add(1);
  }
}
