package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292945 Base-2 expansion of a(n) encodes the steps where numbers of the form 6k+5 are encountered when map x -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * @author Gregory Morse
 */
public class A292945 extends CachedSequence {

  /** Construct the sequence. */
  public A292945() {
    this(new A252463());
  }

  private A292945(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(n.mod(6) == 5 ? 1 : 0));
  }
}
