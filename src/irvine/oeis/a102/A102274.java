package irvine.oeis.a102;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A102274 Primes p such that Q(sqrt(-21p)) has genus characters chi_{-3} = -1, chi_{-7} = -1.
 * @author Gregory Morse
 */
public class A102274 extends FilterSequence {

  /** Construct the sequence. */
  public A102274() {
    super(1, new A000040(), p -> {
      final long r = p.mod(84);
      return r == 47 || r == 59 || r == 83;
    });
  }
}
