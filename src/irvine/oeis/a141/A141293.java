package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A141293 Primes p of the form 4*k+1 which are not of the form r^2 + 1.
 * @author Gregory Morse
 */
public class A141293 extends FilterSequence {

  /** Construct the sequence. */
  public A141293() {
    super(1, new A000040(), n -> new Q(n.subtract(1), 4).isInteger() && (!n.subtract(1).isSquare()));
  }
}
