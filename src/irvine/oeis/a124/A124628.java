package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A124628 Numbers n such that n^3 is zeroless pandigital.
 * @author Gregory Morse
 */
public class A124628 extends FilterSequence {

  /** Construct the sequence. */
  public A124628() {
    super(1, new A000027(), k -> {
      final Z cube = k.pow(3);
      return !Predicates.DIGIT_CONTAINS_ZERO.is(cube) && Functions.DISTINCT_DIGIT_COUNT.i(cube) == 9;
    });
  }
}
