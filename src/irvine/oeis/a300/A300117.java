package irvine.oeis.a300;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A300117 Squarefree odd composite numbers n having a prime factor p such that (p-1)|(n-1).
 * @author Gregory Morse
 */
public class A300117 extends FilterSequence {

  /** Construct the sequence. */
  public A300117() {
    super(1, new A005117(), n -> {
      if (n.isOdd() && !n.isProbablePrime()) {
        for (final Z p : Jaguar.factor(n).toZArray()) {
          if (n.subtract(1).mod(p.subtract(1)).isZero()) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
