package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a064.A064413;

/**
 * A382705 Numbers k which are "delayed" in A064413, that is, k appears after the k-th term.
 * @author Gregory Morse
 */
public class A382705 extends FilterSequence {

  /** Construct the sequence. */
  public A382705() {
    super(1, new A064413(), 1, (n, t) -> t.compareTo(Z.valueOf(n)) < 0);
  }
}
