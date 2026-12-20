package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a050.A050443;

/**
 * A306785 Primes p such that p^2 divides A050443(p).
 * @author Georg Fischer
 */
public class A306785 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A306785() {
    super(1, 0, new A050443(), (n, t) -> n >= 2 && Z.valueOf(n).isProbablePrime() && t.mod((long) n * n) == 0);
  }
}
