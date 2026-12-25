package irvine.oeis.a257;

import irvine.oeis.DirectSequence;
import irvine.oeis.a256.A256450;
import irvine.oeis.transform.DispersionCoordinates;

/**
 * A257681 Column index of A257503: If A257685(n) = 0, then a(n) = A257682(n), otherwise a(n) = a(A257685(n)).
 * @author Gregory Morse
 */
public class A257681 extends DispersionCoordinates {

  /** Construct the sequence. */
  public A257681() {
    super(0, new A256450(),
      DirectSequence.create(new A257685())::a, Output.ROW);
  }
}
