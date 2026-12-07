package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391939 Composite numbers k such that A003415(k) &lt;= A276086(k), where A003415 is the arithmetic derivative and A276086 is the primorial base exp-function.
 * A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A391939 extends FilterSequence {

  /** Construct the sequence. */
  public A391939() {
    super(1, new A000027(), n -> Functions.ARD.z(n).compareTo(Z.ONE) > 0 && !PrimorialDigitArithmetic.encodedAtMost(n, Functions.ARD.z(n).subtract(1)));
  }
}
