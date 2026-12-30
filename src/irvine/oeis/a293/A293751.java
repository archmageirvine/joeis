package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a258.A258020;

/**
 * A293751 Values of positive integer i such that floor(tan(-i)) = 1.
 * @author Gregory Morse
 */
public class A293751 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A293751() {
    super(1, 1, n -> A258020.step(Z.valueOf(-n)).equals(Z.ONE));
  }
}
