package irvine.oeis.a100;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A100351 Numbers n such that n-2^k is a semiprime for all k &gt; 0 with 2^k &lt; n.
 * @author Georg Fischer
 */
public class A100351 extends FilterSequence {

  /** Construct the sequence. */
  public A100351() {
    super(1, new A000027(), n -> {
      if (n.compareTo(Z.TWO) <= 0) {
        return false;
      }
      for (Z t = Z.TWO; t.compareTo(n) < 0; t = t.multiply2()) {
        if (!Predicates.SEMIPRIME.is(n.subtract(t))) {
          return false;
        }
      }
      return true;
    });
  }
}
