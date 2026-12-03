package irvine.oeis.a089;

import irvine.oeis.DirectSequence;
import irvine.oeis.a024.A024619;
import irvine.oeis.a076.A076820;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A089993 Penultimate prime divisor of numbers that are not powers of primes (A024619).
 * @author Gregory Morse
 */
public class A089993 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A089993() {
    super(1, DirectSequence.create(new A076820()), new A024619());
  }
}
