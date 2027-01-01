package irvine.oeis.a363;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A363595 Recursive product of aliquot divisors of n.
 * @author Gregory Morse
 */
public class A363595 extends CachedSequence {

  /** Construct the sequence. */
  public A363595() {
    super(1, (self, n) -> {
      Z prod = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(n)) {
          prod = prod.multiply(d).multiply(self.a(d));
        }
      }
      return prod;
    });
  }
}
