package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000594;

/**
 * A193855 Primes p such that tau(p) is congruent to 1 (mod p), where tau is the Ramanujan tau function.
 * @author Georg Fischer
 */
public class A193855 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A193855() {
    super(1, 1, new A000594(), (n, t) -> Z.valueOf(n).isProbablePrime() && t.subtract(1).mod(n) == 0);
  }
}
