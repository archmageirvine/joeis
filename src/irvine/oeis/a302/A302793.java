package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a193.A193231;

/**
 * A302793 Permutation of nonnegative integers: a(0) = 0; for n &gt;= 1, a(n) = A193231(1+A193231(n-1)), where A193231(n) is blue code of n.
 * @author Gregory Morse
 */
public class A302793 extends CachedSequence {

  /** Construct the sequence. */
  public A302793() {
    this(DirectSequence.create(new A193231()));
  }

  private A302793(final DirectSequence blue) {
    super(0, n -> n.isZero() ? Z.ZERO : blue.a(blue.a(n.subtract(1)).add(1)));
  }
}
