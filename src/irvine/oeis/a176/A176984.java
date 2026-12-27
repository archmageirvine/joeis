package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014574;

/**
 * A176984 Numbers k such that the k-th average of twin prime pairs is a sum of two successive primes.
 * @author Gregory Morse
 */
public class A176984 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A176984() {
    super(1, 1, new A014574(), m -> {
      final Z p = Functions.NEXT_PRIME.z(m.divide2());
      return p.add(Functions.PREV_PRIME.z(p)).equals(m);
    });
  }
}
