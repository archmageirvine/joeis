package irvine.oeis.a276;

import irvine.oeis.a273.A273670;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A276956 Inverse permutation to A276955.
 * @author Gregory Morse
 */
public class A276956 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A276956() {
    super(1, new A273670(),
      DispersionCoordinates::factorialParent, Output.INVERSE);
  }
}
