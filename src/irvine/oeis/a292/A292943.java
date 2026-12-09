package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A292943 a(n) = A292944(A243071(n)); Base-2 expansion of a(n) encodes the steps where numbers of the form 6k+3 are encountered when map x -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * encountered when map x -&gt; A252463(x) is iterated down to 1, starting from x=n.
 * @author Gregory Morse
 */
public class A292943 extends CachedSequence {

  /** Construct the sequence. */
  public A292943() {
    this(new A252463());
  }

  private A292943(final A252463 parent) {
    super(1, (self, n) -> n.isOne() ? Z.ZERO : self.a(parent.a(n)).multiply2().add(n.mod(6) == 3 ? 1 : 0));
  }
}
