package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A373785 Decimal expansion of the area of the Spiral of Theodorus.
 * @author Gregory Morse
 */
public class A373785 extends DecimalExpansionSequence {

  private static CR area() {
    CR sum = CR.ZERO;
    for (int k = 1; k <= 16; ++k) {
      sum = sum.add(CR.valueOf(k).sqrt());
    }
    return sum.divide(2);
  }

  /** Construct the sequence. */
  public A373785() {
    super(1, area());
  }
}
