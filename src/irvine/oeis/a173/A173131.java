package irvine.oeis.a173;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173131 a(n) = (Cosh[(2n-1)ArcSinh[n]])^2.
 * @author Gregory Morse
 */
public class A173131 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A173131() {
    super(0, new A173133(), v -> v.square().add(1));
  }
}
