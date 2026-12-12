package irvine.oeis.a319;

import irvine.oeis.EisensteinResidueUnits;
import irvine.oeis.LambdaSequence;

/**
 * A319446 Exponent of the group of the Eisenstein integers in a reduced system modulo n.
 * @author Gregory Morse
 */
public class A319446 extends LambdaSequence {

  /** Construct the sequence. */
  public A319446() {
    super(1, EisensteinResidueUnits::exponent);
  }
}
