package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005231;

/**
 * A122036 Odd abundant numbers (A005231) which are not in A136446, i.e., not sum of some of their proper divisors &gt; 1.
 * @author Georg Fischer
 */
public class A122036 extends FilterSequence {

  /** Construct the sequence. */
  public A122036() {
    super(1, new A005231(), k -> {
      // Look for the complementary subset among the proper divisors other than 1.
      final int excess = Functions.SIGMA1.z(k).subtract(k.multiply2()).subtract(1).intValueExact();
      Z sums = Z.ONE;
      for (final Z d : Jaguar.factor(k).divisorsSorted()) {
        if (d.compareTo(k) >= 0 || d.compareTo(excess) > 0) {
          break;
        }
        if (!Z.ONE.equals(d)) {
          sums = sums.or(sums.shiftLeft(d.intValueExact()));
        }
      }
      return !sums.testBit(excess);
    });
  }
}
