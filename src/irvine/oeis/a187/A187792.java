package irvine.oeis.a187;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a093.A093506;

/**
 * A187792 Fixed points of the permutation A093506.
 * @author Gregory Morse
 */
public class A187792 extends FilterSequence {

  /** Construct the sequence. */
  public A187792() {
    super(1, new A093506(), (k, n) -> n.equals(Z.valueOf(k)));
  }
}
