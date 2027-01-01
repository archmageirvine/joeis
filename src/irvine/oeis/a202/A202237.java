package irvine.oeis.a202;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A202237 Odd numbers with the same number of prime factors of the form 4*k+1 and 4*k+3.
 * @author Gregory Morse
 */
public class A202237 extends FilterSequence {

  /** Construct the sequence. */
  public A202237() {
    super(1, new A005408(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      int sum = 0;
      for (final Z p : fs.toZArray()) {
        sum += (p.mod(4) == 1 ? 1 : -1) * fs.getExponent(p);
      }
      return sum == 0;
    });
  }
}
