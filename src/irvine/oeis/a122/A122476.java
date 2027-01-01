package irvine.oeis.a122;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A122476 Numbers n such that n and n^3 together contain all ten digits.
 * @author Gregory Morse
 */
public class A122476 extends FilterSequence {

  /** Construct the sequence. */
  public A122476() {
    super(1, new A000027(), k -> Predicates.PANDIGITAL.is(new Z(k.toString() + k.pow(3))));
  }
}
