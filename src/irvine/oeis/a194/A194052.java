package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a014.A014739;

/**
 * A194052 Inverse permutation to A194051; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194052 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194052() {
    super(1, new A014739(), Mode.INVERSE);
  }
}
