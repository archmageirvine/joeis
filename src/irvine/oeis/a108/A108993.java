package irvine.oeis.a108;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108993 a(n) = A108992(n)/(n+1). A(x) = 1/x*series_reversion(x/G108996(x)) where G108996(x) is g.f. of A108996.
 * @author Gregory Morse
 */
public class A108993 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A108993() {
    super(0, new A108992(), (n, t) -> t.divide(n + 1));
  }
}
