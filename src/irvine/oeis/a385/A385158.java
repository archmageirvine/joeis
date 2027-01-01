package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385158 Numbers k such that the sum of the digits of k is a number that appears as a substring of k, and every nonzero digit of k appears in that sum.
 * @author Gregory Morse
 */
public class A385158 extends FilterSequence {

  /** Construct the sequence. */
  public A385158() {
    super(1, new A000027(), n -> {
      final String sum = Functions.DIGIT_SUM.z(n).toString();
      final String s = n.toString();
      return s.contains(sum) && s.chars().allMatch(c -> c == '0' || sum.indexOf(c) >= 0);
    });
  }
}
