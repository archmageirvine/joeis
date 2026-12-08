package irvine.oeis.a296;

import irvine.oeis.StraightToothpickSequence;

/**
 * A296510 Toothpick sequence on triangular grid (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A296510 extends StraightToothpickSequence {

  /** Construct the sequence. */
  public A296510() {
    super(Mode.CYCLIC, 0, 1, 2);
  }
}
