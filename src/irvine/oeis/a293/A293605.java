package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A293605 Primes p such that phi(p-1) &lt; (p-1)/4.
 * @author Gregory Morse
 */
public class A293605 extends FilterSequence {

  /** Construct the sequence. */
  public A293605() {
    super(1, new A000040(), n -> new Q(Functions.PHI.z(n.subtract(1))).compareTo(new Q(n.subtract(1), 4)) < 0);
  }
}
