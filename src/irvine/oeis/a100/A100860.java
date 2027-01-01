package irvine.oeis.a100;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A100860 Lesser of two consecutive primes of forms 4k+3 and 4k+1 respectively.
 * @author Gregory Morse
 */
public class A100860 extends FilterSequence {

  /** Construct the sequence. */
  public A100860() {
    super(1, new A000040(), k -> k.mod(4) == 3 && Functions.NEXT_PRIME.z(k).mod(4) == 1);
  }
}
