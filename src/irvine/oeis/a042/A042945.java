package irvine.oeis.a042;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.FilterSequence;

/**
 * A042945 Numbers congruent to 2,3,6,11 mod 12 missing from A042944 (conjectured to be finite).
 * @author Gregory Morse
 */
public class A042945 extends FilterSequence {

  /** Construct the sequence. */
  public A042945() {
    super(1, new ComplementSequence(1, Z.ONE, new A042944()), k -> {
      final long r = k.mod(12);
      return r == 2 || r == 3 || r == 6 || r == 11;
    });
  }
}
