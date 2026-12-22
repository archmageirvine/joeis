package irvine.oeis.a305;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000244;
import irvine.oeis.a024.A024629;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305658 Powers of 3 in base 3/2.
 * @author Gregory Morse
 */
public class A305658 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305658() {
    super(0, new A000244(), DirectSequence.create(new A024629())::a);
  }
}
