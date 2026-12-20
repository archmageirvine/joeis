package irvine.oeis.a119;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a053.A053696;

/**
 * A119598 Numbers that are repunits in four or more bases.
 * @author Georg Fischer
 */
public class A119598 extends PrependSequence {

  // A repunit of length k+1 in base b lies between b^k and (b+1)^k.
  private static boolean repeated(final Z n) {
    long prev = 0;
    boolean found = false;
    for (int k = 2; k < n.bitLength(); ++k) {
      final long base = n.root(k).longValueExact();
      if (base != prev && Predicates.REPUNIT.is(base, n)) {
        if (found) {
          return true;
        }
        found = true;
      }
      prev = base;
    }
    return false;
  }

  /** Construct the sequence. */
  public A119598() {
    super(1, new FilterSequence(1, new A053696(), A119598::repeated), Z.ONE);
  }
}
