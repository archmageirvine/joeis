package irvine.oeis.a303;

import irvine.oeis.a052.A052330;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303771 Divisor-or-multiple permutation of natural numbers, "Fermi-Dirac piano played with May code": a(n) = A052330(A303767(n)).
 * @author Gregory Morse
 */
public class A303771 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303771() {
    super(0, new A303767(), new A052330()::a);
  }
}
