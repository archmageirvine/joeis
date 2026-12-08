package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194103 Natural fractal sequence of A194102.
 * @author Gregory Morse
 */
public class A194103 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194103() {
    super(1, new A194102(), Mode.FRACTAL);
  }
}
