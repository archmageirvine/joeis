package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A365059
 * @author Gregory Morse
 */
public class A365059 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A365059() {
    super(0);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return j.isOne() ? Z.TWO : multiple(Functions.SOPF.z(j));
  }
}
