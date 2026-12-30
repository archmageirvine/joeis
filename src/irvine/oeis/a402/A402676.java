package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A402676 Numbers whose prime factorization contains one or more even exponents, all of which are equal.
 * @author Gregory Morse
 */
public class A402676 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402676() {
    super(1, k -> {
      final FactorSequence fs = Jaguar.factor(k);
      int even = 0;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        if ((e & 1) == 0) {
          if (even != 0 && even != e) {
            return false;
          }
          even = e;
        }
      }
      return even != 0;
    });
  }
}
