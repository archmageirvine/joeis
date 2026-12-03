package irvine.oeis.a385;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002385;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A385201 Palindromic primes indexed by palindromic primes.
 * @author Gregory Morse
 */
public class A385201 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A385201() {
    super(1, DirectSequence.create(new A002385()), new A002385());
  }
}
