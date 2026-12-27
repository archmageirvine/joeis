package irvine.oeis.a130;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a028.A028388;

/**
 * A130903 Bad primes (version 2). Primes not in A028388.
 * @author Gregory Morse
 */
public class A130903 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A130903() {
    super(1, new A000040(), new A028388());
  }
}
