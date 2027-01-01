package irvine.oeis.a210;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210688 The length of the Collatz (3k+1) sequence for all odd fractions and integers.
 * @author Gregory Morse
 */
public class A210688 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210688() {
    super(1, new A210516(), k -> k.add(1));
  }
}
