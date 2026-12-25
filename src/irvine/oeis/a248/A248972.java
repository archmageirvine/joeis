package irvine.oeis.a248;

import irvine.oeis.DirectSequence;
import irvine.oeis.a020.A020649;
import irvine.oeis.a080.A080076;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A248972 a(n) is the smallest b such that b^((p-1)/2) == -1 (mod p) where p = A080076(n) is the n-th Proth prime.
 * @author Gregory Morse
 */
public class A248972 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A248972() {
    super(1, DirectSequence.create(new A020649()), new A080076());
  }
}
