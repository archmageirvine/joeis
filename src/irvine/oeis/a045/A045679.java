package irvine.oeis.a045;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.FilterSequence;

/**
 * A045679 Numbers congruent to 0,1,4,9 mod 12 missing from A045673 (conjectured to be finite).
 * @author Gregory Morse
 */
public class A045679 extends FilterSequence {

  /** Construct the sequence. */
  public A045679() {
    super(1, new ComplementSequence(1, Z.ONE, new A045673()), k -> {
      final long r = k.mod(12);
      return r == 0 || r == 1 || r == 4 || r == 9;
    });
  }
}
