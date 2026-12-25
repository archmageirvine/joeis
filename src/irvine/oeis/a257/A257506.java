package irvine.oeis.a257;

import irvine.oeis.DirectSequence;
import irvine.oeis.a256.A256450;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A257506 Inverse permutation to A257505.
 * @author Gregory Morse
 */
public class A257506 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A257506() {
    super(1, new A256450(),
      DirectSequence.create(new A257685())::a, Output.INVERSE);
  }
}
