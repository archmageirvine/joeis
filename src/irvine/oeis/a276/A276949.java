package irvine.oeis.a276;

import irvine.oeis.a273.A273670;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A276949 Index of row where n is located in array A276953 (equally: column in A276955).
 * @author Gregory Morse
 */
public class A276949 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A276949() {
    super(0, new A273670(),
      DispersionCoordinates::factorialParent, Output.COLUMN);
  }
}
