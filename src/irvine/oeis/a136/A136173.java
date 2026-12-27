package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.FilterIndexSequence;

/**
 * A136173 Column 2 of triangle A136170.
 * @author Gregory Morse
 */
public class A136173 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A136173() {
    super(0, new A136170(), 3, n -> Functions.TRIANGULAR.z(n).add(2));
  }
}
