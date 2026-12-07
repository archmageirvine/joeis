package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382883;

/**
 * A383018 Numbers k such that A008683(k) = 0 and A382883(k) = -1.
 * @author Gregory Morse
 */
public class A383018 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383018() {
    super(1, 1, new A382883(), (n, v) -> v.equals(Z.NEG_ONE) && Functions.MOBIUS.i(n) == 0);
  }
}
