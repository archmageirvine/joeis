package irvine.oeis.a375;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A375072 Biquadratefree numbers (A046100) that are not cubefree (A004709).
 * @author Gregory Morse
 */
public class A375072 extends FilterSequence {

  /** Construct the sequence. */
  public A375072() {
    super(1, new A000027(), n -> Jaguar.factor(n).maxExponent() == 3);
  }
}
