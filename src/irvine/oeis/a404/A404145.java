package irvine.oeis.a404;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A404145 Numbers r such that f(r-1) and f(r) are both prime, where f(r) = 1 + 8*Sum_{i=1..r} i^2.
 * @author Gregory Morse
 */
public class A404145 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A404145() {
    super(1, r -> {
      final Z t = Functions.PYRAMIDAL.z(r).multiply(8).add(1);
      return t.isProbablePrime() && t.subtract(Z.valueOf(r).square().multiply(8)).isProbablePrime();
    });
  }
}
