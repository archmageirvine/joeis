package irvine.oeis.a338;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A338325 Biquadratefree powerful numbers: numbers whose exponents in their prime factorization are either 2 or 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338325 extends FilterSequence {
  /** Construct the sequence. */
  public A338325() {
    super(1, new A001694(), n -> Jaguar.factor(n).maxExponent() <= 3);
  }
}
