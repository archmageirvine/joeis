package irvine.oeis.a228;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000196;
import irvine.oeis.a081.A081738;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A228423 Sum of the squared primes less than or equal to n.
 * @author Gregory Morse
 */
public class A228423 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A228423() {
    super(1, DirectSequence.forceCreate(1, new A081738()), new A000196());
  }
}
