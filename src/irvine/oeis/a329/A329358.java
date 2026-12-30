package irvine.oeis.a329;

import irvine.oeis.FilterSequence;
import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000027;

/**
 * A329358 Numbers whose binary expansion has Lyndon and co-Lyndon factorizations of equal lengths.
 * @author Gregory Morse
 */
public class A329358 extends FilterSequence {

  /** Construct the sequence. */
  public A329358() {
    super(1, new A000027(), n -> LyndonFactorSequence.binary(n.longValueExact(), false, false, false).length == LyndonFactorSequence.binary(n.longValueExact(), false, false, true).length);
  }
}
