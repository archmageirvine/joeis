package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a252.A252463;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A320110 Restricted growth sequence transform of function f: f(1) = 0, f(n) = A046523(A252463(n)) for n &gt; 1.
 * @author Gregory Morse
 */
public class A320110 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A320110() {
    this(new A252463(), new A046523());
  }

  private A320110(final A252463 parent, final A046523 bigO) {
    super(1, new CachedSequence(1, n -> n.isOne() ? Z.ZERO : bigO.a(parent.a(n))));
  }
}
