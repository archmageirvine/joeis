package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259982 Decimal expansion of 1/2^20.
 * @author Georg Fischer
 */
public class A259982 extends FiniteSequence {

  /** Construct the sequence. */
  public A259982() {
    super(0, FINITE, new Z[0]);
    // The numerator over 10^20 is 5^20.
    final Z n = Z.FIVE.pow(20);
    for (int k = 19; k >= 0; --k) {
      add(n.divide(Z.TEN.pow(k)).mod(Z.TEN));
    }
  }
}
