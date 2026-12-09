package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a302.A302042;

/**
 * A326190 Length of the shortest path to 1 when starting from x=n and on each iteration step one may always choose either transition x -&gt; A032742(x) or x -&gt; A302042(x).
 * either transition x -&gt; A032742(x) or x -&gt; A302042(x).
 * @author Gregory Morse
 */
public class A326190 extends CachedSequence {

  /** Construct the sequence. */
  public A326190() {
    this(new A302042());
  }

  private A326190(final A302042 discard) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ZERO;
      }
      return self.a(n.divide(Functions.LPF.z(n))).min(self.a(discard.a(n))).add(1);
    });
  }
}
