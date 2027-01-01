package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A403600 allocated for Zolt\u00e1n Baranyi.
 * @author Sean A. Irvine
 */
public class A403600 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403600() {
    super(1, k -> k <= 14 || Functions.TRIANGULAR.z(k).add(1).makeOdd().isProbablePrime());
  }
}
