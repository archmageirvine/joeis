package irvine.oeis.a174;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A174397 Sum of any three adjacent digits of n^2 is a square.
 * @author Gregory Morse
 */
public class A174397 extends FilterSequence {

  /** Construct the sequence. */
  public A174397() {
    super(1, new A000027(), n -> {
      if (n.compareTo(Z.TEN) < 0) {
        return false;
      }
      final String s = n.square().toString();
      for (int k = 2; k < s.length(); ++k) {
        if (!Predicates.SQUARE.is(s.charAt(k) + s.charAt(k - 1) + s.charAt(k - 2) - 3 * '0')) {
          return false;
        }
      }
      return true;
    });
  }
}
