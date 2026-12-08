package irvine.oeis.a251;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A251538 Numbers k such that A098548(2*k+3) &gt; A098548(2*k+1) + 6.
 * @author Gregory Morse
 */
public class A251538 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A251538() {
    super(1, new A251537(), v -> v.subtract(1).divide2());
  }
}
