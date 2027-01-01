package irvine.oeis.a180;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A180455 Central term of five successive prime numbers whose average is a prime.
 * @author Gregory Morse
 */
public class A180455 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A180455() {
    super(5, 1, 0, 3, Mode.AVERAGE);
  }
}
