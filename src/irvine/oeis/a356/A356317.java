package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356317 Numbers k such that k does not divide the least j &gt;= k for which k and A276086(j) are coprime, where A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A356317 extends FilterSequence {

  /** Construct the sequence. */
  public A356317() {
    super(1, new A000027(), n -> !PrimorialCoprimeRounding.round(n, true).mod(n).isZero());
  }
}
