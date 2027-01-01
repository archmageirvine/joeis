package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331203 Numbers k such that k/(digsum(k)) is an integer cube.
 * @author Gregory Morse
 */
public class A331203 extends FilterSequence {

  /** Construct the sequence. */
  public A331203() {
    super(1, new A000027(), k -> {
      final Z[] qr = k.divideAndRemainder(Functions.DIGIT_SUM.z(k));
      return qr[1].isZero() && Predicates.CUBE.is(qr[0]);
    });
  }
}
