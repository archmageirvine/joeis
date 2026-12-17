package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A204141 Numbers m such that both m and m/7 are zeroless pandigital numbers (A050289).
 * @author Georg Fischer
 */
public class A204141 extends FiniteSequence {

  /** Construct the sequence. */
  public A204141() {
    super(1, FINITE, new Z[0]);
    final A204140 seq = new A204140();
    for (Z n; (n = seq.next()) != null; ) {
      add(n.multiply(7));
    }
  }
}
