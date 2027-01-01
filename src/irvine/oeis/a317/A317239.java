package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.a316.A316996;

/**
 * A317239 Number of partitions of n into distinct parts with an even sum of Hamming weights.
 * @author Gregory Morse
 */
public class A317239 extends A316996 {

  @Override
  protected Z signed(final Z value) {
    return value;
  }
}
