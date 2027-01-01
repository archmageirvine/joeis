package irvine.oeis.a120;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A120564 Numbers n such that n together with its double and triple contain every digit.
 * @author Gregory Morse
 */
public class A120564 extends FilterSequence {

  /** Construct the sequence. */
  public A120564() {
    super(1, new A000027(), k -> Predicates.PANDIGITAL.is(new Z(k.toString() + k.multiply2() + k.multiply(3))));
  }
}
