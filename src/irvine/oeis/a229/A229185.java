package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A229185 Numbers incremented by their digit product produce a cube.
 * @author Gregory Morse
 */
public class A229185 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A229185() {
    super(1, 0, n -> {
      final Z value = Z.valueOf(n).add(Functions.DIGIT_PRODUCT.z(10, n));
      return value.root(3).pow(3).equals(value);
    });
  }
}
