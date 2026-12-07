package irvine.oeis.a111;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.a046.A046665;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A111426 Difference between largest and smallest prime factor of the n-th composite number.
 * @author Gregory Morse
 */
public class A111426 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A111426() {
    super(1, DirectSequence.create(new A046665()), new A002808());
  }
}
