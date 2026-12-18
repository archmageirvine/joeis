package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a023.A023198;

/**
 * A230608 Numbers k with abundancy 4 &lt;= sigma(k)/k &lt; 5.
 * @author Georg Fischer
 */
public class A230608 extends FilterSequence {

  /** Construct the sequence. */
  public A230608() {
    super(1, new A023198(), k -> Functions.SIGMA1.z(k).compareTo(k.multiply(5)) < 0);
  }
}
