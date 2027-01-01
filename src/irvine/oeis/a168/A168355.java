package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A168355 Products of 3 distinct primes whose binary expansion is palindromic.
 * @author Gregory Morse
 */
public class A168355 extends FilterSequence {

  /** Construct the sequence. */
  public A168355() {
    super(1, new A006995(), n -> Functions.OMEGA.i(n) == 3 && Functions.BIG_OMEGA.i(n) == 3);
  }
}
