package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A347874 Odd composites for which A342926(n) is even and A342926(2*n) is a multiple of 3.
 * @author Gregory Morse
 */
public class A347874 extends FilterSequence {

  /**
   * Test the arithmetic derivative conditions on an odd n.
   * @param n odd input
   * @return true if both residues vanish
   */
  public static boolean matches(final Z n) {
    final Z s = Functions.SIGMA1.z(n);
    // sigma(2*n)=3*s and (3*s)'=s+3*s'.
    return s.mod(3) == (2 * n.mod(3)) % 3 && Functions.ARD.z(s).isOdd();
  }

  /** Construct the sequence. */
  public A347874() {
    super(1, new A005408(), n -> COMPOSITE.test(n) && matches(n));
  }
}
