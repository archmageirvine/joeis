package irvine.oeis.a083;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002113;

/**
 * A083764 n-th row of the following triangle contains n palindromic multiples of n beginning with n. Sequence contains the triangle by rows.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A083764 extends FiniteSequence {

  private static List<Z> terms(final boolean sum, final boolean divide) {
    final List<Z> res = new ArrayList<>();
    // The next row would require palindromes divisible by 10.
    for (int n = 1; n < 10; ++n) {
      final A002113 palindromes = new A002113();
      Z total = Z.ZERO;
      int count = 0;
      while (count < n) {
        final Z p = palindromes.next();
        if (p.mod(10) == n && p.mod(n) == 0) {
          ++count;
          final Z term = divide ? p.divide(n) : p;
          if (sum) {
            total = total.add(term);
          } else {
            res.add(term);
          }
        }
      }
      if (sum) {
        res.add(total);
      }
    }
    return res;
  }

  /**
   * Construct a variant of the triangle.
   * @param sum return row sums
   * @param divide divide each row by its index
   */
  protected A083764(final boolean sum, final boolean divide) {
    super(1, FINITE, terms(sum, divide));
  }

  /** Construct the sequence. */
  public A083764() {
    this(false, false);
  }
}
