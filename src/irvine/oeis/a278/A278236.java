package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a276.A276076;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278236 The smallest number with same prime signature as A276076(n) has, where A276076 is the factorial base exp-
 * function.
 * @author Gregory Morse
 */
public class A278236 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278236() {
    super(0, DirectSequence.create(new A046523()), new A276076());
  }
}
