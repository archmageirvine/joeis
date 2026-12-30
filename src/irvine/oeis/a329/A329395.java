package irvine.oeis.a329;

import irvine.oeis.FilterSequence;
import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000027;

/**
 * A329395 Numbers whose binary expansion without the most significant (first) digit has Lyndon and co-Lyndon factorizations of equal lengths.
 * @author Gregory Morse
 */
public class A329395 extends FilterSequence {

  /** Construct the sequence. */
  public A329395() {
    super(1, new A000027(), n -> LyndonFactorSequence.binary(n.longValueExact(), true, false, false).length == LyndonFactorSequence.binary(n.longValueExact(), true, false, true).length);
  }
}
