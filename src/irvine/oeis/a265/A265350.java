package irvine.oeis.a265;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A265350 Numbers whose factorial base representation (A007623) contains at least one of the nonzero digits occurs more than once (although not necessarily in adjacent positions).
 * more than once (although not necessarily in adjacent positions).
 * @author Gregory Morse
 */
public class A265350 extends FilterSequence {

  /** Construct the sequence. */
  public A265350() {
    super(1, new A001477(), n -> !(ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).distinct().count() == ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).count()));
  }
}
