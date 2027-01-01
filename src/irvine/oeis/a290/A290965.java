package irvine.oeis.a290;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A290965 Let n = p1^e1*...*pj^ej*...*pm^em be the prime factorization of n &gt; 1, with the primes in increasing order and ej &gt; 0. If for some j &lt; m the sum p1^2 + ... + pj^2 &gt; p(j+1), then n is in the sequence.
 * @author Gregory Morse
 */
public class A290965 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A290965() {
    super(1, 1, n -> {
      Z sum = Z.ZERO;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (sum.compareTo(p) > 0) {
          return true;
        }
        sum = sum.add(p.square());
      }
      return false;
    });
  }
}
