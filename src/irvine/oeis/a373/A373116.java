package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A373116 Fibonacci numbers whose digits product is a positive perfect power (A001597).
 * @author Gregory Morse
 */
public class A373116 extends FilterSequence {

  /** Construct the sequence. */
  public A373116() {
    super(1, new A000045(), (k, n) -> {
      final Z t = Functions.DIGIT_PRODUCT.z(n);
      return k != 2 && !t.isZero() && (t.isOne() || Predicates.POWER.is(t));
    });
  }
}
