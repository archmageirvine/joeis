package irvine.oeis.a294;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A294472 Squarefree numbers whose odd prime factors are all consecutive primes.
 * @author Gregory Morse
 */
public class A294472 extends FilterSequence {

  /** Construct the sequence. */
  public A294472() {
    super(1, new A005117(), n -> {
      Z prev = null;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (prev != null && !Functions.NEXT_PRIME.z(prev).equals(p)) {
          return false;
        }
        if (p.isOdd()) {
          prev = p;
        }
      }
      return true;
    });
  }
}
