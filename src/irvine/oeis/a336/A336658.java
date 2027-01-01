package irvine.oeis.a336;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a189.A189982;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336658 Numbers k such that k and k+1 both have the prime signature (2,1,1,1) (A189982).
 * @author Gregory Morse
 */
public class A336658 extends IntersectionSequence {

  /** Construct the sequence. */
  public A336658() {
    super(1, new A189982(), new SimpleTransformSequence(new A189982(), n -> n.subtract(1)));
  }
}
