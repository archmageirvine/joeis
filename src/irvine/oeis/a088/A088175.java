package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A088175 Primes such that the next two primes are a twin prime pair.
 * @author Gregory Morse
 */
public class A088175 extends FilterSequence {

  /** Construct the sequence. */
  public A088175() {
    super(1, new A000040(), n -> Functions.NEXT_PRIME.z(n).add(2).abs().isProbablePrime());
  }
}
