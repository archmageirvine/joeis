package irvine.oeis.a236;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A236674 Exponents of powers of 3 that do not contain all ten decimal digits.
 * @author Gregory Morse
 */
public class A236674 extends FilterSequence {

  /** Construct the sequence. */
  public A236674() {
    super(1, new A001477(), k -> !Predicates.PANDIGITAL.is(Z.THREE.pow(k)));
  }
}
