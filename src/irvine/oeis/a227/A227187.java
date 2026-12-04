package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A227187 Numbers n whose factorial base representation A007623(n) contains at least one nonleading zero. (Zero is also included as a(0)).
 * also included as a(0)).
 * @author Gregory Morse
 */
public class A227187 extends FilterSequence {

  /** Construct the sequence. */
  public A227187() {
    super(0, new A001477(), n -> n.isZero() || ZUtils.factorialBaseList(n).contains(Z.ZERO));
  }
}
