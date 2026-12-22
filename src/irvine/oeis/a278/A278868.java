package irvine.oeis.a278;

import irvine.oeis.a002.A002109;
import irvine.oeis.transform.HankelTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A278868 Second series of Hankel determinants based on hyperfactorial/4.
 * @author Gregory Morse
 */
public class A278868 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A278868() {
    super(0, new SimpleTransformSequence(0, new A002109().skip(2), v -> v.divide(4)));
  }
}
