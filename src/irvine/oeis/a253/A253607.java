package irvine.oeis.a253;

import irvine.oeis.DifferenceSequence;

/**
 * A253607 First differences of A253580, when the tree is seen as flattened list.
 * @author Gregory Morse
 */
public class A253607 extends DifferenceSequence {
  /** Construct the sequence. */
  public A253607() {
    super(0, new A253580());
  }
}
