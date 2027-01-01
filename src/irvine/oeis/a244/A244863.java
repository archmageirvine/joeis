package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A244863 Semiprimes whose digit sum is a perfect square.
 * @author Gregory Morse
 */
public class A244863 extends FilterSequence {

  /** Construct the sequence. */
  public A244863() {
    super(1, new A001358(), n -> Functions.DIGIT_SUM.z(n).isSquare());
  }
}
