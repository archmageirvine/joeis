package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A244733 Semiprimes sp such that sp plus its digit sum is a perfect square.
 * @author Gregory Morse
 */
public class A244733 extends FilterSequence {

  /** Construct the sequence. */
  public A244733() {
    super(1, new A001358(), n -> n.add(Functions.DIGIT_SUM.l(n)).isSquare());
  }
}
