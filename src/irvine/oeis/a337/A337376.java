package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.ArrayList;
import java.util.List;

/**
 * A337376 Primorial deflation (numerator) of Doudna-tree.
 * @author Gregory Morse
 */
public class A337376 extends LambdaSequence {

  /**
   * Construct one component of the reduced fraction.
   * @param denominator select the denominator instead of the numerator
   */
  protected A337376(final boolean denominator) {
    super(0, n -> component(n, denominator));
  }

  /** Construct the sequence. */
  public A337376() {
    this(false);
  }

  private static Z component(final long n, final boolean denominator) {
    final List<Integer> exponents = new ArrayList<>();
    long bits = n;
    while (bits != 0) {
      int e = 0;
      while ((bits & 1) != 0) {
        ++e;
        bits >>>= 1;
      }
      exponents.add(e);
      bits >>>= 1;
    }
    Z value = Z.ONE;
    for (int k = 0; k < exponents.size(); ++k) {
      final int diff = exponents.get(k) - (k + 1 == exponents.size() ? 0 : exponents.get(k + 1));
      final int power = denominator ? -diff : diff;
      if (power > 0) {
        value = value.multiply(Functions.PRIME.z(k + 1).pow(power));
      }
    }
    return value;
  }
}
