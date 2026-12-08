package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A331302 Number of 4k+3 composites encountered when traversing from n to the root of A005940-tree.
 * @author Gregory Morse
 */
public class A331302 extends CachedSequence {

  /** Construct the sequence. */
  public A331302() {
    this(new A252463());
  }

  private A331302(final A252463 parent) {
    super(1, (self, n) -> n.isOne() || Functions.BIG_OMEGA.i(n) == 1
      ? Z.ZERO : self.a(parent.a(n)).add(n.mod(4) == 3 ? 1 : 0));
  }
}
