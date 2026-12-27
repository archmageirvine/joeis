package irvine.oeis.a138;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138691 Numbers of the form 68+p^2 (where p is a prime).
 * @author Gregory Morse
 */
public class A138691 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138691() {
    super(1, new A000040(), p -> p.square().add(68));
  }
}
