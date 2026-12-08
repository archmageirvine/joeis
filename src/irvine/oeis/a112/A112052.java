package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112052 a(n) = 2*A112051(n)+1.
 * @author Gregory Morse
 */
public class A112052 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112052() {
    super(1, new A112051(), v -> v.multiply2().add(1));
  }
}
