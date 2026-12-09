package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A302055 An arithmetic derivative analog for nonstandard factorization process based on the sieve of Eratosthenes (A083221).
 * (A083221).
 * @author Gregory Morse
 */
public class A302055 extends CachedSequence {

  /** Construct the sequence. */
  public A302055() {
    this(new A302042());
  }

  private A302055(final A302042 discard) {
    super(0, (self, n) -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return Z.ZERO;
      }
      final Z d = discard.a(n);
      return Functions.LPF.z(n).multiply(self.a(d)).add(d);
    });
  }
}
