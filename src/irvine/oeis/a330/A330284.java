package irvine.oeis.a330;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a006.A006285;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A330284 Numbers k such that both k and k+2 are de Polignac numbers (A006285).
 * @author Gregory Morse
 */
public class A330284 extends IntersectionSequence {

  /** Construct the sequence. */
  public A330284() {
    super(1, new A006285(), new SimpleTransformSequence(new A006285(), n -> n.subtract(2)));
  }
}
