package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A354081 Positive integers k such that the first digit of k is divisible by the product of all the remaining digits of k.
 * @author Gregory Morse
 */
public class A354081 extends FilterSequence {

  /** Construct the sequence. */
  public A354081() {
    super(1, new A000027(), k -> {
      final int d = Functions.LEADING_DIGIT.i(k);
      return !Predicates.DIGIT_CONTAINS_ZERO.is(k) && Z.valueOf(d * d).mod(Functions.DIGIT_PRODUCT.z(k)).isZero();
    });
  }
}
