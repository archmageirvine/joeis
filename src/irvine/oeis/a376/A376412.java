package irvine.oeis.a376;

import irvine.oeis.Combiner;
import irvine.oeis.a122.A122242;

/**
 * A376412 a(n) = A122242(4+n) XOR 16*A122242(n).
 * @author Gregory Morse
 */
public class A376412 extends Combiner {

  /** Construct the sequence. */
  public A376412() {
    super(new A122242().skip(4), new A122242(), (a, b) -> a.xor(b.shiftLeft(4)));
  }
}
