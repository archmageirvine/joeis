package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A322382 a(n) = p*a(n/p) + 1, where p is the smallest prime divisor of n; a(1)=0.
 * @author Gregory Morse
 */
public class A322382 extends CachedSequence {

  /** Construct the sequence. */
  public A322382() {
    super(1, (self, n) -> {
      if (Z.ONE.equals(n)) {
        return Z.ZERO;
      }
      final Z p = Functions.LPF.z(n);
      return self.a(n.divide(p)).multiply(p).add(1);
    });
  }
}
