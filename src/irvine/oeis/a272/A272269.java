package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A272269 Numbers n such that 11^n does not contain all ten decimal digits.
 * @author Gregory Morse
 */
public class A272269 extends FilterSequence {

  /** Construct the sequence. */
  public A272269() {
    super(1, new A001477(), k -> !Predicates.PANDIGITAL.is(Z.valueOf(11).pow(k)));
  }
}
