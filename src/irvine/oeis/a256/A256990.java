package irvine.oeis.a256;

import irvine.math.z.Z;

/**
 * A256990 One-based row index of n in array A256995.
 * @author Gregory Morse
 */
public class A256990 extends A256989 {

  @Override
  protected Z value(final long row, final Z previous) {
    return previous == null ? Z.valueOf(row) : previous;
  }
}
