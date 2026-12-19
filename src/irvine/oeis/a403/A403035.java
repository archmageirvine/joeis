package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;

/**
 * A403035 allocated for Paolo Xausa.
 * @author Sean A. Irvine
 */
public class A403035 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403035() {
    super(1, 2, new A403031(), (n, k) -> Functions.SIGMA0.z(n - 1).subtract(1).multiply2().compareTo(k) < 0);
  }
}
