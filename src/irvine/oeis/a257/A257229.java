package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.HyperoperationSequence;

/**
 * A257229 Pentatorial sequence.
 * @author Georg Fischer
 */
public class A257229 extends HyperoperationSequence {

  private static Z pentatorial(final long n) {
    return n <= 0 ? Z.valueOf(n) : hyper(5, n, pentatorial(n - 1).longValueExact());
  }

  /** Construct the sequence. */
  public A257229() {
    super(-1, A257229::pentatorial);
  }
}
