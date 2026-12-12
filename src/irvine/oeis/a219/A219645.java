package irvine.oeis.a219;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219645
 * @author Gregory Morse
 */
public class A219645 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219645() {
    super(0, new A219643().skip(1), n -> n.subtract(1));
  }
}
