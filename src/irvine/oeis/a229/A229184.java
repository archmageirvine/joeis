package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A229184 Numbers decremented by their digit product produce a cube.
 * @author Gregory Morse
 */
public class A229184 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A229184() {
    super(1, 0, n -> {
      final Z value = Z.valueOf(n).subtract(Functions.DIGIT_PRODUCT.z(10, n));
      return value.root(3).pow(3).equals(value);
    });
  }
}
