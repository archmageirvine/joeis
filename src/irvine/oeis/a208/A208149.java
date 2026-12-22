package irvine.oeis.a208;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A208149 Primes prime(k) such that prime(k) &lt;= 2^(prime(k+1) - prime(k)).
 * @author Gregory Morse
 */
public class A208149 extends FilterSequence {

  /** Construct the sequence. */
  public A208149() {
    super(1, new A000040(), n ->
      new Q(n).compareTo(new Q(Z.valueOf(2)).pow(Functions.NEXT_PRIME.z(n)
        .subtract(n).longValueExact())) <= 0);
  }
}
