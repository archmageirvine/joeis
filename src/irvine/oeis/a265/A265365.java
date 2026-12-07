package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a263.A263273;
import irvine.oeis.a264.A264978;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265365 Permutation of nonnegative integers: a(n) = A264978(A263273(n)).
 * @author Gregory Morse
 */
public class A265365 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265365() {
    super(0, DirectSequence.create(new A264978()), new A263273());
  }
}
