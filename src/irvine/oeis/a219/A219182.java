package irvine.oeis.a219;

import irvine.math.z.Z;

/**
 * A219182 Maximum number of partitions of n into any number k of distinct prime parts or 0 if there are no such partitions.
 * @author Gregory Morse
 */
public class A219182 extends A219181 {

  @Override
  protected Z select(final Z previous, final Z current) {
    return previous.max(current);
  }
}
