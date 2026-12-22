package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A104783 Prime numbers p such that pi(p) + 2*p is a square.
 * @author Gregory Morse
 */
public class A104783 extends FilterSequence {

  /** Construct the sequence. */
  public A104783() {
    super(1, new A000040(), n -> Functions.PRIME_PI.z(n).add(n.multiply(2)).isSquare());
  }
}
