package irvine.oeis.a231;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A231271 Numbers k such that k and k+d are both odious (A000069) or both evil (A001969) for every divisor d of k.
 * @author Gregory Morse
 */
public class A231271 extends FilterSequence {

  /** Construct the sequence. */
  public A231271() {
    super(1, new A000027(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (((n.bitCount() ^ n.add(d).bitCount()) & 1) != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
