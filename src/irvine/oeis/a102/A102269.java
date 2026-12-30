package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A102269 Primes p such that Q(sqrt(-21p)) has genus characters chi_{-3} = +1, chi_{-7} = +1.
 * @author Gregory Morse
 */
public class A102269 extends FilterSequence {

  /** Construct the sequence. */
  public A102269() {
    super(1, new A000040(), p -> {
      final long r = p.mod(84);
      return r == 43 || r == 67 || r == 79;
    });
  }
}
