package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A360552 Numbers &gt; 1 whose distinct prime factors have integer median.
 * @author Gregory Morse
 */
public class A360552 extends FilterSequence {

  /** Construct the sequence. */
  public A360552() {
    super(1, new A000027(), k -> !k.isOne() && (k.isOdd() || Functions.OMEGA.i(k) != 2));
  }
}
