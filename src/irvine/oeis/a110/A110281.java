package irvine.oeis.a110;

import irvine.math.z.Z;

/**
 * A110281 A floretion-generated sequence calculated using the same rules given for A108618 with initial seed x = + .5'i + .5'ii' + .5'ij' + .5'ik'; version: "basei".
 * @author Gregory Morse
 */
public class A110281 extends A110279 {

  @Override
  protected Z select(final Z a, final Z b, final Z c, final Z d) {
    return c;
  }
}
