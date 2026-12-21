package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A124773 Number of permutations associated with compositions in standard order.
 * @author Gregory Morse
 */
public class A124773 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124773() {
    super(0, 0, p -> {
      Z prod = Z.ONE;
      int total = 0;
      for (int k = p.length - 1; k >= 0; --k) {
        total += p[k];
        prod = prod.multiply(Binomial.binomial(total - 1, p[k] - 1));
        prod = prod.multiply(Functions.FACTORIAL.z(p[k] - 1));
      }
      return prod;
    });
  }
}
