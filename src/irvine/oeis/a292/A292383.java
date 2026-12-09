package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292383 Base-2 expansion of a(n) encodes the steps where numbers of the form 4k+3 are encountered when map x -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * @author Gregory Morse
 */
public class A292383 extends CachedSequence {

  /** Construct the sequence. */
  public A292383() {
    this(new A252463());
  }

  private A292383(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(n.mod(4) == 3 ? 1 : 0));
  }
}
