package irvine.oeis.a351;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351327 Numbers whose trajectory under iteration of the product of squares of nonzero digits map includes 1.
 * @author Gregory Morse
 */
public class A351327 extends FilterSequence {

  /** Construct the sequence. */
  public A351327() {
    super(1, new A000027(), n -> {
      final Set<Z> seen = new HashSet<>();
      Z k = n;
      while (!k.isOne() && seen.add(k)) {
        k = Functions.DIGIT_NZ_PRODUCT.z(k).square();
      }
      return k.isOne();
    });
  }
}
