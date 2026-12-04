package irvine.oeis.a227;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A227132 Numbers k for which there is an odd number of nonzero digits when k is written in the factorial base (A007623).
 * (A007623).
 * @author Gregory Morse
 */
public class A227132 extends FilterSequence {

  /** Construct the sequence. */
  public A227132() {
    super(1, new A001477(), n -> (ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).count() & 1) != 0);
  }
}
