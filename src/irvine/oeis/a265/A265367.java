package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a263.A263273;
import irvine.oeis.a264.A264975;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265367 Permutation of nonnegative integers: a(n) = A264974(A263272(A263273(n))).
 * @author Gregory Morse
 */
public class A265367 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265367() {
    super(0, DirectSequence.create(new A264975()), new A263273());
  }
}
