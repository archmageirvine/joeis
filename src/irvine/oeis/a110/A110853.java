package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A110853 Squares of the form prime(k)*(k+1)^2 + 1.
 * @author Georg Fischer
 */
public class A110853 extends FilterSequence {

  /** Construct the sequence. */
  public A110853() {
    super(1, new SingleTransformSequence(1, (p, k) -> p.multiply(Z.valueOf(k + 1L).square()).add(1), "", new A000040()), SQUARE);
  }
}
