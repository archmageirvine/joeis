package irvine.oeis.a266;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A266451 Semiprimes that are the sum of six consecutive semiprimes.
 * @author Gregory Morse
 */
public class A266451 extends FilterSequence {

  /** Construct the sequence. */
  public A266451() {
    super(1, new FixedWindowSums(new A001358(), 6), SEMIPRIME);
  }
}
