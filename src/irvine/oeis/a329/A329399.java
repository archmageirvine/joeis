package irvine.oeis.a329;

import java.util.Arrays;

import irvine.oeis.FilterSequence;
import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000027;

/**
 * A329399 Numbers whose reversed binary expansion has uniform Lyndon factorization.
 * @author Gregory Morse
 */
public class A329399 extends FilterSequence {

  /** Construct the sequence. */
  public A329399() {
    super(1, new A000027(), n -> Arrays.stream(LyndonFactorSequence.binary(n.longValueExact(), false, true, false)).distinct().count() == 1);
  }
}
