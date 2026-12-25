package irvine.oeis.a276;

import irvine.oeis.transform.DispersionCoordinates;
import irvine.oeis.triangle.IteratedDispersion;

/**
 * A276944 Inverse permutation to A276943.
 * @author Gregory Morse
 */
public class A276944 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A276944() {
    super(1, IteratedDispersion.seeds(IteratedDispersion::primorialShift),
      n -> preimage(n, IteratedDispersion::primorialShift), Output.TRANSPOSED_INVERSE);
  }
}
