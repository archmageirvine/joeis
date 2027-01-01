package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A308040 Numbers k such that k - prevprime(k-1) is prime where prevprime(n) is the largest prime &lt; n.
 * @author Gregory Morse
 */
public class A308040 extends FilterSequence {

  /** Construct the sequence. */
  public A308040() {
    super(1, new A000027().skip(3), k -> k.subtract(Functions.PREV_PRIME.z(k.subtract(1))).isProbablePrime());
  }
}
