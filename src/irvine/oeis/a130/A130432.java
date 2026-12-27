package irvine.oeis.a130;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a014.A014778;

/**
 * A130432 For digit n from 1 to 9, a(n) = the number of numbers m such that m is equal to the number of n's in the decimal digits of all numbers &lt;= m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A130432 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param sum return the sum rather than the count
   */
  protected A130432(final boolean sum) {
    super(1, FINITE, new Z[0]);
    for (int digit = 1; digit < 10; ++digit) {
      final A014778 seq = new A014778(digit);
      add(sum ? Arrays.stream(seq.getInitTerms()).reduce(Z.ZERO, Z::add) : Z.valueOf(seq.size()));
    }
  }

  /** Construct the sequence. */
  public A130432() {
    this(false);
  }
}
