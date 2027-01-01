package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A258451 a(n) = 1 + a(n-1)/gcd(a(n-1),n) with a(0)=3.
 * @author Gregory Morse
 */
public class A258451 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A258451() {
    super(0, (self, n) -> {
      final Z prev = self.a(n - 1);
      return prev.divide(prev.gcd(Z.valueOf(n))).add(1);
    }, "3");
  }
}
