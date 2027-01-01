package irvine.oeis.a337;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a095.A095096;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337287 Numbers k such that both k and k+1 are in A095096.
 * @author Gregory Morse
 */
public class A337287 extends IntersectionSequence {

  /** Construct the sequence. */
  public A337287() {
    super(1, new A095096(), new SimpleTransformSequence(new A095096(), n -> n.subtract(1)));
  }
}
