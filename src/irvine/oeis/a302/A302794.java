package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a193.A193231;

/**
 * A302794 Permutation of nonnegative integers: a(0) = 0; for n &gt;= 1, a(n) = 1+A193231(A193231(n)-1), where A193231(n) is blue code of n.
 * @author Gregory Morse
 */
public class A302794 extends CachedSequence {

  /** Construct the sequence. */
  public A302794() {
    this(DirectSequence.create(new A193231()));
  }

  private A302794(final DirectSequence blue) {
    super(0, n -> n.isZero() ? Z.ZERO : blue.a(blue.a(n).subtract(1)).add(1));
  }
}
