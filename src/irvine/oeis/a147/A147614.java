package irvine.oeis.a147;

import irvine.oeis.Combiner;
import irvine.oeis.a139.A139250;
import irvine.oeis.a160.A160124;

/**
 * A147614 a(n) = number of grid points that are covered after n-th stage of A139250, assuming the toothpicks have length 2.
 * length 2.
 * @author Gregory Morse
 */
public class A147614 extends Combiner {

  /** Construct the sequence. */
  public A147614() {
    super(new A139250(), new A160124(), (a, b) -> a.isZero() ? a : a.multiply2().add(1).subtract(b));
  }
}
