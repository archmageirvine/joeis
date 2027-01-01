package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A295865 Numbers k, the smallest of at least 4 consecutive numbers x, for which phi(x) &lt;= phi(x+1).
 * @author Gregory Morse
 */
public class A295865 extends FilterSequence {

  /** Construct the sequence. */
  public A295865() {
    super(1, new A000027(), n -> {
      Z prev = Functions.PHI.z(n);
      for (int k = 1; k < 4; ++k) {
        final Z next = Functions.PHI.z(n.add(k));
        if (next.compareTo(prev) < 0) {
          return false;
        }
        prev = next;
      }
      return true;
    });
  }
}
