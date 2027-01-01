package irvine.oeis.a337;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a020.A020899;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337290 Numbers k such that both k and k+1 are in A020899.
 * @author Gregory Morse
 */
public class A337290 extends IntersectionSequence {

  /** Construct the sequence. */
  public A337290() {
    super(1, new A020899(), new SimpleTransformSequence(new A020899(), n -> n.subtract(1)));
  }
}
