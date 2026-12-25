package irvine.oeis.a276;

import irvine.oeis.a273.A273670;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A276951 Index of column where n is located in array A276953 (equally: row in A276955).
 * @author Gregory Morse
 */
public class A276951 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A276951() {
    super(0, new A273670(),
      DispersionCoordinates::factorialParent, Output.ROW);
  }
}
