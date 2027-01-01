package irvine.oeis.a374;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A374847 Numbers k which can be written as k = r+s where r and s are elements of the Collatz trajectory of k.
 * @author Gregory Morse
 */
public class A374847 extends FilterSequence {

  /** Construct the sequence. */
  public A374847() {
    super(1, new A000027(), n -> {
      final Set<Z> seen = new HashSet<>();
      Z x = n;
      while (!x.isOne()) {
        x = Functions.COLLATZ.z(x);
        if (x.compareTo(n) < 0) {
          seen.add(x);
          if (seen.contains(n.subtract(x))) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
