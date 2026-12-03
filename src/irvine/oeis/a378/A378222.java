package irvine.oeis.a378;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.a074.A074206;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A378222 Number of ordered factorizations of the odd part of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A378222 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A378222() {
    super(1, DirectSequence.create(new A074206()), new A000265());
  }
}
