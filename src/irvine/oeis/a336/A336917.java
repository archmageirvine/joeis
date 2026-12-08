package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A336917 Number of iterations of x -&gt; A252463(x) needed before the result is deficient, when starting from x=n.
 * @author Gregory Morse
 */
public class A336917 extends CachedSequence {

  /** Construct the sequence. */
  public A336917() {
    this(new A252463());
  }

  private A336917(final A252463 parent) {
    super(1, (self, n) -> Functions.SIGMA1.z(n).compareTo(n.multiply2()) < 0 ? Z.ZERO : self.a(parent.a(n)).add(1));
  }
}
