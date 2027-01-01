package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A325511 Numbers whose prime signature is that of a factorial number.
 * @author Gregory Morse
 */
public class A325511 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A325511() {
    super(e -> {
      // The exponents in a factorial are already in nonincreasing order.
      Z min = Z.ONE;
      for (int k = 0; k < e.length; ++k) {
        min = min.multiply(Functions.PRIME.z(k + 1).pow(e[k]));
      }
      int j = 1;
      while (Functions.FACTORIAL.z(j).compareTo(min) < 0) {
        ++j;
      }
      return Functions.FACTORIAL.z(j).equals(min);
    });
  }
}
