package irvine.oeis.a376;

import irvine.oeis.Combiner;
import irvine.oeis.a122.A122245;

/**
 * A376415 a(n) = A122245(4+n) XOR 16*A122245(n).
 * @author Gregory Morse
 */
public class A376415 extends Combiner {

  /** Construct the sequence. */
  public A376415() {
    super(new A122245().skip(4), new A122245(), (a, b) -> a.xor(b.shiftLeft(4)));
  }
}
