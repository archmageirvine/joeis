package irvine.oeis.a356;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356008 A variant of Look and Say sequence (A005150) based on exponents in prime factorization of n (see Comments section for precise definition).
 * @author Gregory Morse
 */
public class A356008 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param values include the repeated values
   * @param lengths include the run lengths
   */
  protected A356008(final boolean values, final boolean lengths) {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z result = Z.ONE;
      int k = 0;
      int pos = 1;
      for (final Z p : fs.toZArray()) {
        final int index = Functions.PRIME_PI.i(p);
        if (index > pos) {
          if (values) {
            ++k;
          }
          if (lengths) {
            result = result.multiply(Functions.PRIME.z(++k).pow(index - pos));
          }
        }
        final int e = fs.getExponent(p);
        if (index == pos && index > 1 && fs.getExponent(Functions.PRIME.z(index - 1)) == e) {
          if (lengths) {
            result = result.multiply(Functions.PRIME.z(k));
          }
        } else {
          if (values) {
            result = result.multiply(Functions.PRIME.z(++k).pow(e));
          }
          if (lengths) {
            result = result.multiply(Functions.PRIME.z(++k));
          }
        }
        pos = index + 1;
      }
      return result;
    });
  }

  /** Construct the sequence. */
  public A356008() {
    this(true, true);
  }
}
