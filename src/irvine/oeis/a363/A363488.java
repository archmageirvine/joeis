package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A363488 Even numbers whose prime factorization has at least as many 2's as non-2's.
 * @author Gregory Morse
 */
public class A363488 extends FilterSequence {

  /** Construct the sequence. */
  public A363488() {
    super(1, new A000027(), k -> k.isEven() && Functions.BIG_OMEGA.i(k) <= 2 * k.getLowestSetBit());
  }
}
