package irvine.oeis.a131;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005188;

/**
 * A131994 Sum of all n-digit Narcissistic numbers.
 * @author Georg Fischer
 */
public class A131994 extends FiniteSequence {

  /** Construct the sequence. */
  public A131994() {
    super(1, FINITE, new Z[0]);
    final ArrayList<Z> sums = new ArrayList<>();
    for (final Z n : new A005188().getInitTerms()) {
      final int digits = Functions.DIGIT_LENGTH.i(n);
      while (sums.size() < digits) {
        sums.add(Z.ZERO);
      }
      sums.set(digits - 1, sums.get(digits - 1).add(n));
    }
    for (final Z sum : sums) {
      add(sum);
    }
  }
}
