package irvine.oeis.a381;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A381034 Numbers that have a digit &gt; 1 in their primorial base expansion, and that are multiples of the corresponding radix prime of the least significant such digit.
 * @author Gregory Morse
 */
public class A381034 extends FilterSequence {

  /** Construct the sequence. */
  public A381034() {
    super(1, new A000027(), A381034::matches);
  }

  private static boolean matches(final Z n) {
    final List<Z> d = PrimorialDigits.digits(n);
    for (int k = d.size() - 1; k >= 0; --k) {
      if (d.get(k).compareTo(Z.ONE) > 0) {
        return n.mod(Functions.PRIME.l(d.size() - k)) == 0;
      }
    }
    return false;
  }
}
