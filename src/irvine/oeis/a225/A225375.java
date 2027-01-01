package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A225375 Odd numbers with exactly 2 distinct prime factors.
 * @author Gregory Morse
 */
public class A225375 extends FilterSequence {

  /** Construct the sequence. */
  public A225375() {
    super(1, new A000027(), k -> k.isOdd() && Functions.OMEGA.i(k) == 2);
  }
}
