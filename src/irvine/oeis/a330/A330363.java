package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A330363 58 consecutive function values of the prime generating polynomial P(x) = (1/72)*x^6 + (1/24)*x^5 - (1583/72)*x^4 - (3161/24)*x^3 + (200807/36)*x^2 + (97973/3)*x - 11351: abs(P(n)) is prime for -45 &lt;= n &lt;= 12.
 * @author Georg Fischer, Gregory Morse
 */
public class A330363 extends FiniteSequence {

  /** Construct the sequence. */
  public A330363() {
    super(-45, FINITE, new Z[0]);
    for (long x = -45; x <= 12; ++x) {
      add(Z.valueOf((((((x + 3) * x - 1583) * x - 9483) * x + 401614) * x + 2351352) * x / 72 - 11351));
    }
  }
}
