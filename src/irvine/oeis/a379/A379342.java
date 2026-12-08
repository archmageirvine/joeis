package irvine.oeis.a379;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378684;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A379342 a(n) = A378684(A378684(n)).
 * @author Gregory Morse
 */
public class A379342 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A379342() {
    super(1, DirectSequence.create(new A378684()), new A378684());
  }
}
