package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;

/**
 * A334902 Infinitary practical numbers (A334901) whose number of divisors is not a power of 2.
 * @author Gregory Morse
 */
public class A334902 extends FilterSequence {

  /** Construct the sequence. */
  public A334902() {
    super(1, new A334901(), k -> Functions.SIGMA0.z(k).bitCount() != 1);
  }
}
