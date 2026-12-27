package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.FilterIndexSequence;

/**
 * A366150 a(n) = A366149(n, n).
 * @author Gregory Morse
 */
public class A366150 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A366150() {
    super(0, new A366149(), 0, n -> Functions.TRIANGULAR.z(n + 1).subtract(1));
  }
}
