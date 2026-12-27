package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a104.A104272;

/**
 * A214934 Numbers R(k) such that R(k) &gt;= 2k log R(k), where R(k) = A104272(k) is the k-th Ramanujan prime.
 * @author Georg Fischer, Gregory Morse
 */
public class A214934 extends FiniteSequence {

  /** Construct the sequence. */
  public A214934() {
    super(1, FINITE, new Z[0]);
    // Nicholson's bound in A214934 rules out k > 201.
    final A104272 primes = new A104272();
    for (int k = 1; k <= 201; ++k) {
      final Z p = primes.next();
      if (p.longValueExact() >= 2 * k * Math.log(p.doubleValue())) {
        add(p);
      }
    }
  }
}
