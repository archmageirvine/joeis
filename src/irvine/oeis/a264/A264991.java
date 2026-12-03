package irvine.oeis.a264;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A264991 Permutation of nonnegative integers: a(n) = A264989(A264985(n)).
 * @author Gregory Morse
 */
public class A264991 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A264991() {
    super(0, DirectSequence.create(new A264989()), new A264985());
  }
}
