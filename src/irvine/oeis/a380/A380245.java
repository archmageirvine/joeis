package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378684;
import irvine.oeis.a379.A379343;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380245 a(n) = A378684(A379343(n)).
 * @author Gregory Morse
 */
public class A380245 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A380245() {
    super(1, DirectSequence.create(new A378684()), new A379343());
  }
}
