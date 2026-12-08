package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194076 Inverse permutation to A194075; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194076 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194076() {
    super(1, new A194073(), Mode.INVERSE);
  }
}
