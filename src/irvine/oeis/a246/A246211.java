package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.CachedSequence;

/**
 * A246211 Self-inverse permutation of natural numbers: a(0) = 0, a(1) = 1, and for n &gt; 1, if A117966(n) &lt; 0, a(n) = A117967(1+a(-(A117966(n)))), otherwise a(n) = A117968(a(A117966(n)-1)).
 * a(n) = A117967(1+a(-(A117966(n)))), otherwise a(n) = A117968(a(A117966(n)-1)).
 * @author Gregory Morse
 */
public class A246211 extends CachedSequence {

  /** Construct the sequence. */
  public A246211() {
    super(0, (self, n) -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return n;
      }
      final Z signed = BalancedTernaryCode.decode(n);
      final Z image = self.a(signed.signum() < 0 ? signed.negate() : signed.subtract(1));
      return BalancedTernaryCode.encode(signed.signum() < 0 ? image.add(1) : image.negate());
    });
  }
}
