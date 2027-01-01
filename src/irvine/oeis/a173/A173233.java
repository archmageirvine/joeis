package irvine.oeis.a173;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a002.A002822;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173233 Numbers k such that k and k+3 are in A002822.
 * @author Gregory Morse
 */
public class A173233 extends IntersectionSequence {

  /** Construct the sequence. */
  public A173233() {
    super(1, new A002822(), new SimpleTransformSequence(new A002822(), n -> n.subtract(3)));
  }
}
