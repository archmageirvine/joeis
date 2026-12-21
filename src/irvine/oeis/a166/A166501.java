package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A166501 Primes p such that (p reversed)+4 is also a prime.
 * @author Gregory Morse
 */
public class A166501 extends FilterSequence {

  /** Construct the sequence. */
  public A166501() {
    super(1, new A000040(), n -> Functions.REVERSE.z(10, n).add(4).isProbablePrime());
  }
}
