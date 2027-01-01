package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.a014.A014418;

/**
 * A244161 Greedy Catalan Base (A014418) interpreted as base-4 numbers, then shown in decimal.
 * @author Gregory Morse
 */
public class A244161 extends A014418 {

  @Override
  protected Z append(final Z value, final Z digit) {
    return value.shiftLeft(2).add(digit);
  }
}
