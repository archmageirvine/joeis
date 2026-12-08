package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382883;

/**
 * A383105 Numbers k such that A382883(k) != A008683(k).
 * @author Gregory Morse
 */
public class A383105 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383105() {
    super(1, 1, new A382883(), (n, v) -> !v.equals(Functions.MOBIUS.z(n)));
  }
}
