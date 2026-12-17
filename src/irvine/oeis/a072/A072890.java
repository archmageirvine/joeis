package irvine.oeis.a072;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A072890 The 28-cycle of the n =&gt; sigma(n)-n process, where sigma(n) is the sum of divisors of n (A000203).
 * @author Georg Fischer
 */
public class A072890 extends FiniteSequence {

  /**
   * Construct an aliquot cycle, repeating the initial member at the end.
   * @param start a member of the cycle
   */
  protected A072890(final long start) {
    super(1, FINITE, new Z[0]);
    final Z first = Z.valueOf(start);
    Z n = first;
    do {
      add(n);
      n = Functions.SIGMA1.z(n).subtract(n);
    } while (!n.equals(first));
    add(first);
  }

  /** Construct the sequence. */
  public A072890() {
    this(14316);
  }
}
