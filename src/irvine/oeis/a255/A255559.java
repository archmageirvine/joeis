package irvine.oeis.a255;

import irvine.oeis.a055.A055938;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A255559 One-based column index of n in array A255555.
 * @author Gregory Morse
 */
public class A255559 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A255559() {
    super(1, new A055938().prepend(1),
      DispersionCoordinates::binaryParent, Output.COLUMN);
  }
}
