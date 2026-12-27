package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.FilterIndexSequence;

/**
 * A136172 Column 1 of triangle A136170.
 * @author Gregory Morse
 */
public class A136172 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A136172() {
    super(0, new A136170(), 2, n -> Functions.TRIANGULAR.z(n).add(1));
  }
}
