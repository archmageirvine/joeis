package irvine.oeis.a173;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a002.A002822;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173232 Numbers k such that k and k+2 are both members of A002822.
 * @author Gregory Morse
 */
public class A173232 extends IntersectionSequence {

  /** Construct the sequence. */
  public A173232() {
    super(1, new A002822(), new SimpleTransformSequence(new A002822(), n -> n.subtract(2)));
  }
}
