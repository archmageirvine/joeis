package irvine.oeis.a264;

import irvine.oeis.DirectSequence;
import irvine.oeis.a246.A246200;
import irvine.oeis.a263.A263272;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A264968 Permutation of nonnegative integers: a(n) = A246200(A263272(n)).
 * @author Gregory Morse
 */
public class A264968 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A264968() {
    super(0, DirectSequence.forceCreate(0, new A246200()), new A263272());
  }
}
