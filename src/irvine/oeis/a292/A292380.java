package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292380 Base-2 expansion of a(n) encodes the steps where multiples of 4 are encountered when map x -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * A252463(x) is iterated down to 1, starting from x=n.
 * @author Gregory Morse
 */
public class A292380 extends CachedSequence {

  /** Construct the sequence. */
  public A292380() {
    this(new A252463());
  }

  private A292380(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(n.mod(4) == 0 ? 1 : 0));
  }
}
