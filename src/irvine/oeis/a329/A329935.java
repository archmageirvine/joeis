package irvine.oeis.a329;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a019.A019506;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329935 Numbers k such that k and k+1 are both hoax numbers (A019506).
 * @author Gregory Morse
 */
public class A329935 extends IntersectionSequence {

  /** Construct the sequence. */
  public A329935() {
    super(1, new A019506(), new SimpleTransformSequence(new A019506(), n -> n.subtract(1)));
  }
}
