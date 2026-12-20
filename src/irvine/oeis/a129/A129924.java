package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a061.A061354;

/**
 * A129924 Primes p such that p divides both A061354(p-3) and A061354(p-1).
 * @author Georg Fischer
 */
public class A129924 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A129924() {
    // The last two summands 1/(p-2)! and 1/(p-1)! cancel modulo p.
    super(1, 3, new A061354(), (p, t) -> Z.valueOf(p).isProbablePrime() && t.mod(p) == 0);
  }
}
