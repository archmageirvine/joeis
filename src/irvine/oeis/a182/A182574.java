package irvine.oeis.a182;

import irvine.math.z.Zeckendorf;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A182574 Primes that have seven terms in their Zeckendorf representation.
 * @author Gregory Morse
 */
public class A182574 extends FilterSequence {

  /** Construct the sequence. */
  public A182574() {
    super(1, new A000040(), p -> Zeckendorf.encode(p).bitCount() == 7);
  }
}
