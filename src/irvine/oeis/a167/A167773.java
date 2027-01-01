package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167773 Primes p with property that (p-previous prime) &lt; 6 or (next prime-p) &lt; 6.
 * @author Gregory Morse
 */
public class A167773 extends FilterSequence {

  /** Construct the sequence. */
  public A167773() {
    super(1, new A000040(), p -> Functions.NEXT_PRIME.z(p).subtract(p).compareTo(Z.SIX) < 0
      || p.subtract(Functions.PREV_PRIME.z(p)).compareTo(Z.SIX) < 0);
  }
}
