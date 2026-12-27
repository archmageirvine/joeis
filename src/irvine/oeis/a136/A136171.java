package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.FilterIndexSequence;

/**
 * A136171 Column 0 of triangle A136170.
 * @author Gregory Morse
 */
public class A136171 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A136171() {
    super(0, new A136170(), 1, n -> Functions.TRIANGULAR.z(n));
  }
}
