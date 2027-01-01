package irvine.oeis.a328;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001481;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328223 Numbers k such that both k and k+4 are sums of two squares.
 * @author Gregory Morse
 */
public class A328223 extends IntersectionSequence {

  /** Construct the sequence. */
  public A328223() {
    super(1, new A001481(), new SimpleTransformSequence(new A001481(), n -> n.subtract(4)));
  }
}
