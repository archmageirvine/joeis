package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A182150 Semiprimes that are also semiprime when their digits are sorted into nondecreasing order.
 * @author Gregory Morse
 */
public class A182150 extends FilterSequence {

  /** Construct the sequence. */
  public A182150() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_SORT_ASCENDING.z(n)));
  }
}
