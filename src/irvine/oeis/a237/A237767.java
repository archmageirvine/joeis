package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A237767 Integers whose product of digits is a nonzero cube.
 * @author Gregory Morse
 */
public class A237767 extends FilterSequence {

  /** Construct the sequence. */
  public A237767() {
    super(1, new A000027(), n -> {
      final Z p = Functions.DIGIT_PRODUCT.z(n);
      return !p.isZero() && Predicates.CUBE.is(p);
    });
  }
}
