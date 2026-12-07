package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a028.A028872;

/**
 * A194037 Inverse permutation to A194036; contains every positive integer exactly once.
 * @author Gregory Morse
 */
public class A194037 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194037() {
    super(0, new A028872(), Mode.INVERSE);
  }
}
