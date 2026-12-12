package irvine.oeis.a376;

import irvine.oeis.Combiner;
import irvine.oeis.a122.A122242;

/**
 * A376402 Bitwise XOR (centrally aligned) of two consecutive terms of A122242.
 * @author Gregory Morse
 */
public class A376402 extends Combiner {

  /** Construct the sequence. */
  public A376402() {
    super(new A122242().skip(1), new A122242(), (a, b) -> a.xor(b.shiftLeft(1)));
  }
}
