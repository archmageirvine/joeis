package irvine.oeis.a348;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A348744 Lexicographically earliest bijection from primes to odd primes where each prime of the form 4k+1 is mapped to the next larger prime that is of the same form.
 * @author Gregory Morse
 */
public class A348744 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A348744() {
    super(1, new A348746(), new A000040());
  }
}
