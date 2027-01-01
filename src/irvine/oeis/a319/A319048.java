package irvine.oeis.a319;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319048 a(n) is the greatest k such that A000010(k) divides n where A000010 is the Euler totient function.
 * @author Gregory Morse
 */
public class A319048 extends LambdaSequence {

  /** Construct the sequence. */
  public A319048() {
    super(1, n -> {
      Z max = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final TreeSet<Z> preimages = InverseEuler.inversePhi(d);
        if (!preimages.isEmpty()) {
          max = max.max(preimages.last());
        }
      }
      return max;
    });
  }
}
