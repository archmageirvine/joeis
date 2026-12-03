package irvine.oeis.a265;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A265349 Numbers in whose factorial base representation (A007623) no digit &gt; 0 occurs more than once.
 * @author Gregory Morse
 */
public class A265349 extends FilterSequence {

  /** Construct the sequence. */
  public A265349() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).distinct().count() == ZUtils.factorialBaseList(n).stream().filter(d -> !d.isZero()).count());
  }
}
