package irvine.oeis.a255;

import irvine.oeis.a055.A055938;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A255556 Inverse permutation to A255555.
 * @author Gregory Morse
 */
public class A255556 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A255556() {
    super(1, new A055938().prepend(1),
      DispersionCoordinates::binaryParent, Output.INVERSE);
  }
}
