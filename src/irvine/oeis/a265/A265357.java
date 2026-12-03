package irvine.oeis.a265;

import irvine.oeis.DirectSequence;
import irvine.oeis.a263.A263272;
import irvine.oeis.a264.A264989;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A265357 Permutation of nonnegative integers: a(n) = A264989(A263272(n)).
 * @author Gregory Morse
 */
public class A265357 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A265357() {
    super(0, DirectSequence.create(new A264989()), new A263272());
  }
}
