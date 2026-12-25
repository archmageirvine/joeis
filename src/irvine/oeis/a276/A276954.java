package irvine.oeis.a276;

import irvine.oeis.a273.A273670;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A276954 Inverse permutation to A276953.
 * @author Gregory Morse
 */
public class A276954 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A276954() {
    super(1, new A273670(),
      DispersionCoordinates::factorialParent, Output.TRANSPOSED_INVERSE);
  }
}
