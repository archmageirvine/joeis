package irvine.oeis.a390;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A390950 Powerful numbers with more than 2 distinct prime factors.
 * @author Gregory Morse
 */
public class A390950 extends FilterSequence {

  /** Construct the sequence. */
  public A390950() {
    super(1, new A001694(), n -> Functions.OMEGA.i(n) > 2);
  }
}
