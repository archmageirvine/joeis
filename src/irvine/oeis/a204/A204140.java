package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a050.A050289;

/**
 * A204140 Numbers m such that both m and 7m are zeroless pandigital numbers (A050289).
 * @author Georg Fischer
 */
public class A204140 extends FiniteSequence {

  /** Construct the sequence. */
  public A204140() {
    super(1, FINITE, new Z[0]);
    final A050289 seq = new A050289();
    for (Z n; (n = seq.next()) != null; ) {
      final long m = n.longValueExact() * 7;
      if (m >= 1000000000) {
        break;
      }
      if (Functions.SYNDROME.i(m) == 1022) {
        add(n);
      }
    }
  }
}
