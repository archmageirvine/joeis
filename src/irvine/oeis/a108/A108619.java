package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108619 A quaternion-generated sequence calculated using the rules given in the comment box with initial seed x = .5'i + .5'j + .5'k + .5e; version: "base".
 * @author Gregory Morse
 */
public class A108619 extends A108618 {

  @Override
  protected Z select(final Z a, final Z b) {
    return b;
  }
}
