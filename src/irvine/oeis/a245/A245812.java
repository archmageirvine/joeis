package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A245812 Self-inverse permutation of natural numbers: a(0) = 0, a(1) = 1, and for n &gt; 1, if A065620(n) &lt; 0, a(n) = A065621(1+a(-(A065620(n)))), otherwise a(n) = A048724(a(A065620(n)-1)).
 * a(n) = A065621(1+a(-(A065620(n)))), otherwise a(n) = A048724(a(A065620(n)-1)).
 * @author Gregory Morse
 */
public class A245812 extends CachedSequence {

  /** Construct the sequence. */
  public A245812() {
    super(0, (self, n) -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return n;
      }
      final Z inverseGray = Functions.GRAY_DECODE.z(n);
      final Z ordinal = self.a(inverseGray.divide2());
      return Functions.GRAY_ENCODE.z(ordinal.multiply2().add(inverseGray.isEven() ? 1 : 0));
    });
  }
}
