package irvine.oeis.a355;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A355640 a(0) = 0, and for any n &gt; 0, a(n) is the least positive multiple of n whose balanced ternary expansion contains as many negative trits as positive trits.
 * @author Gregory Morse
 */
public class A355640 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A355640() {
    super(0, new A355639(), (n, t) -> t.multiply(n));
  }
}
