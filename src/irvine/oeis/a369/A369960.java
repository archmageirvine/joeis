package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A369960 Numbers k such that A003415(k) &gt;= A276086(k) and gcd(k, A003415(k)) = gcd(k, A276086(k)) &gt; 1, where A003415 is the arithmetic derivative, and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A369960 extends FilterSequence {

  /** Construct the sequence. */
  public A369960() {
    super(1, new A369959(), n -> !Functions.ARD.z(n).gcd(n).isOne());
  }
}
