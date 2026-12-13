package irvine.oeis.a319;

import irvine.oeis.EisensteinResidueUnits;
import irvine.oeis.LambdaSequence;

/**
 * A319447 a(n) is the rank of the multiplicative group of Eisenstein integers modulo n.
 * @author Gregory Morse
 */
public class A319447 extends LambdaSequence {

  /** Construct the sequence. */
  public A319447() {
    super(1, EisensteinResidueUnits::rank);
  }
}
