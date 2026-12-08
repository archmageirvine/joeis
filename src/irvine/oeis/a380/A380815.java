package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378684;
import irvine.oeis.a379.A379343;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380815 a(n) = A379343(A378684(n)).
 * @author Gregory Morse
 */
public class A380815 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A380815() {
    super(1, DirectSequence.create(new A379343()), new A378684());
  }
}
