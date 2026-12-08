package irvine.oeis.a239;
// manually 2026-12-08.ack/mulr at 2026-12-08 

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A239614 a(n) = A239611(n) / A079458(n).
 * Multiplicative with: a(2^e) = 2*e, and a(p^e) = e+1 for an odd prime p.
 * @author Georg Fischer
 */
public class A239614 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A239614() {
    super(1, (p, e) -> p.equals(Z.TWO) ? Z.valueOf(2L * e) : Z.valueOf(e + 1L));
  }
}
