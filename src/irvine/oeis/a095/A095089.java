package irvine.oeis.a095;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A095089 Fib101 primes, i.e., primes p whose Zeckendorf-expansion A014417(p) ends as one, zero, one.
 * @author Gregory Morse
 */
public class A095089 extends FilterSequence {

  /** Construct the sequence. */
  public A095089() {
    super(1, new A000040(), p -> Zeckendorf.encode(p).mod(8) == 5);
  }
}
