package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000330;

/**
 * A194049 Inverse permutation to A194048; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194049 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194049() {
    super(1, new A000330().skip(1), Mode.INVERSE);
  }
}
