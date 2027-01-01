package irvine.oeis.a119;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;
import irvine.util.Permutation;

/**
 * A119378 Palindromic composites such that some digit permutation is prime.
 * @author Gregory Morse
 */
public class A119378 extends FilterSequence {

  /** Construct the sequence. */
  public A119378() {
    super(1, new A002113(), n -> {
      if (n.mod(3) != 0 && !n.isProbablePrime()) {
        final Permutation perm = Permutation.permuter(n);
        int[] digits;
        while ((digits = perm.next()) != null) {
          if (digits[0] != 0 && Permutation.permToZ(digits).isProbablePrime()) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
