package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a375.A375136;

/**
 * A385576 Numbers whose prime indices have the same number of distinct elements as maximal anti-runs.
 * @author Gregory Morse
 */
public class A385576 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A385576() {
    super(1, 1, new A375136(), (n, t) -> Functions.OMEGA.z(n).equals(t));
  }
}
