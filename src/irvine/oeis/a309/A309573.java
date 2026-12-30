package irvine.oeis.a309;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309573 a(n) is the sum of lattice points enumerated by the square number spiral falling on the circumference of circles centered at the origin of radii n.
 * @author Gregory Morse
 */
public class A309573 extends LambdaSequence {

  /** Construct the sequence. */
  public A309573() {
    super(0, n -> {
      final Z r = Z.valueOf(n).square();
      Z sum = r;
      for (long x = 1; x <= n && Z.valueOf(x).square().multiply2().compareTo(r) < 0; ++x) {
        final Z y2 = r.subtract(Z.valueOf(x).square());
        if (Predicates.SQUARE.is(y2)) {
          sum = sum.add(y2.multiply2());
        }
      }
      return sum.multiply(16);
    });
  }
}
