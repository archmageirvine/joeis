package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A253474 Numbers n such that the difference between n^2 and largest prime less than n^2 is not prime.
 * @author Gregory Morse
 */
public class A253474 extends FilterSequence {

  /** Construct the sequence. */
  public A253474() {
    super(1, new A000027().skip(1), k -> {
      final Z m = k.square();
      return !m.subtract(Functions.PREV_PRIME.z(m)).isProbablePrime();
    });
  }
}
