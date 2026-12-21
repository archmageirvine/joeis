package irvine.oeis.a278;

import irvine.oeis.a002.A002109;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A278860 First series of Hankel determinants based on hyperfactorial.
 * @author Gregory Morse
 */
public class A278860 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A278860() {
    super(0, new A002109().skip(1));
  }
}
