package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;

/**
 * A370348 Numbers k such that there are fewer divisors of prime indices of k than there are prime indices of k.
 * @author Gregory Morse
 */
public class A370348 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A370348() {
    super(1, 1, new A370820(), (n, v) -> Functions.BIG_OMEGA.l(n) > v.longValueExact());
  }
}
