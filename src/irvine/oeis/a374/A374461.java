package irvine.oeis.a374;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374461 Numbers k such that k and k+1 are both nonsquarefree exponentially odd numbers (A374459).
 * @author Gregory Morse
 */
public class A374461 extends IntersectionSequence {

  /** Construct the sequence. */
  public A374461() {
    super(1, new A374459(), new SimpleTransformSequence(new A374459(), n -> n.subtract(1)));
  }
}
