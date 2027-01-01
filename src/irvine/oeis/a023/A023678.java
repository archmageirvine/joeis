package irvine.oeis.a023;

import irvine.math.z.Z;

/**
 * A023678 y values corresponding to the x values in A023677.
 * @author Gregory Morse
 */
public class A023678 extends A023677 {

  @Override
  protected Z select(final Z x, final Z y) {
    return y;
  }
}
