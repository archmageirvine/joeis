package irvine.oeis.a095;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A095086 Fib001 primes, i.e., primes p whose Zeckendorf-expansion A014417(p) ends with two zeros and final 1.
 * @author Gregory Morse
 */
public class A095086 extends FilterSequence {

  /** Construct the sequence. */
  public A095086() {
    super(1, new A000040(), p -> Zeckendorf.encode(p).mod(8) == 1);
  }
}
