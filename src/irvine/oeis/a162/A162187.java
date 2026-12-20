package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A162187 a(0)=4 and a(n+1)=a(n)!.
 * @author Georg Fischer
 */
public class A162187 extends CachedSequence {

  /** Construct the sequence. */
  public A162187() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.FOUR : Functions.FACTORIAL.z(self.a(n - 1)));
  }
}
