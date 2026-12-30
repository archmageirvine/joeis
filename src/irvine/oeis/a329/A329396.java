package irvine.oeis.a329;

import java.util.Arrays;

import irvine.oeis.FilterSequence;
import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000027;

/**
 * A329396 Numbers k such that the co-Lyndon factorization of the binary expansion of k is uniform.
 * @author Gregory Morse
 */
public class A329396 extends FilterSequence {

  /** Construct the sequence. */
  public A329396() {
    super(1, new A000027(), n -> Arrays.stream(LyndonFactorSequence.binary(n.longValueExact(), false, false, true)).distinct().count() == 1);
  }
}
