package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a054.A054347;

/**
 * A194058 Inverse permutation to A194054; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194058 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194058() {
    super(1, new A054347().skip(1), Mode.INVERSE);
  }
}
