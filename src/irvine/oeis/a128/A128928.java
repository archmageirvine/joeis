package irvine.oeis.a128;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A128928 Smallest member p of a triple of primes (p,p+8,p+20).
 * @author Gregory Morse
 */
public class A128928 extends FilterSequence {

  /** Construct the sequence. */
  public A128928() {
    super(1, new A000040(), n -> n.add(8).abs().isProbablePrime() && n.add(20).abs().isProbablePrime());
  }
}
