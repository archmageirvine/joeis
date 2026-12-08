package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;

/**
 * A194070 Natural fractal sequence of A194069.
 * @author Gregory Morse
 */
public class A194070 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194070() {
    super(1, new A194069(), Mode.FRACTAL);
  }
}
