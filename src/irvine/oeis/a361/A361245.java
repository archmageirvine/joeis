package irvine.oeis.a361;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A361245 Number of noncrossing 2,3 cacti with n nodes.
 * @author Gregory Morse
 */
public class A361245 extends LambdaSequence {

  /** Construct the sequence. */
  public A361245() {
    super(0, n -> {
      final long r = n - 1;
      Z term = Binomial.binomial(3 * r, r);
      Z sum = term;
      // Successive multinomial terms for j triangles and r - 2j bridges.
      for (long j = 0; 2 * j + 1 < r; ++j) {
        term = term.multiply(r - 2 * j).multiply(r - 2 * j - 1).divide(3 * r - j).divide(j + 1);
        sum = sum.add(term);
      }
      return sum.divide(2 * r + 1);
    }, 1);
  }
}
