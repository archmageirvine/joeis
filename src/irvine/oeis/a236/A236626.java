package irvine.oeis.a236;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A236626 Sum of all parts of all overcompositions of n.
 * @author Gregory Morse
 */
public class A236626 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A236626() {
    super(1, new A236002().skip(), (n, v) -> v.multiply(n));
  }
}
