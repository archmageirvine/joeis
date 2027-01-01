package irvine.oeis.a275;

import irvine.math.z.Z;

/**
 * A275897 Read the infinite chessboard underlying A065188 by successive antidiagonals and record when the queens are encountered. Here the rows and columns are indexed starting at 0 (as in A275895).
 * @author Gregory Morse
 */
public class A275897 extends A275899 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(x + y - 2).multiply(x + y - 1).divide2().add(x - 1);
  }
}
