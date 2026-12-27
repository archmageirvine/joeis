package irvine.oeis.a138;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138692 Numbers of the form 86+p^2 (where p is a prime).
 * @author Gregory Morse
 */
public class A138692 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138692() {
    super(1, new A000040(), p -> p.square().add(86));
  }
}
