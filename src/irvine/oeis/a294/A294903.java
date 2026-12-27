package irvine.oeis.a294;

import irvine.oeis.a091.A091050;
import irvine.oeis.a175.A175526;

/**
 * A294903 Number of divisors of n that are in A257691.
 * @author Gregory Morse
 */
public class A294903 extends A091050 {

  /** Construct the sequence. */
  public A294903() {
    super(new A175526(), false, false);
  }
}
