package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a050.A050937;

/**
 * A135956 Members of A050937 (nonprime Fibonacci numbers with prime index) with 5 or more distinct prime factors.
 * @author Georg Fischer
 */
public class A135956 extends FilterSequence {

  /** Construct the sequence. */
  public A135956() {
    super(1, new A050937(), v -> Functions.OMEGA.i(v) >= 5);
  }
}
