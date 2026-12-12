package irvine.oeis.a376;

import irvine.oeis.Combiner;
import irvine.oeis.a122.A122245;

/**
 * A376405 Bitwise XOR (centrally aligned) of two consecutive terms of A122245.
 * @author Gregory Morse
 */
public class A376405 extends Combiner {

  /** Construct the sequence. */
  public A376405() {
    super(new A122245().skip(1), new A122245(), (a, b) -> a.xor(b.shiftLeft(1)));
  }
}
