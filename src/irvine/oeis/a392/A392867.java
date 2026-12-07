package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A392867 Numbers k such that A276086(A003415(k)) &lt;= k, where A003415 is the arithmetic derivative and A276086 is the primorial base exp-function.
 * is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A392867 extends FilterSequence {

  /** Construct the sequence. */
  public A392867() {
    super(1, new A000027(), n -> PrimorialDigitArithmetic.encodedAtMost(Functions.ARD.z(n), n));
  }
}
