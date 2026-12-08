package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a087.A087483;

/**
 * A194066 Natural fractal sequence of A087483.
 * @author Gregory Morse
 */
public class A194066 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194066() {
    super(1, new A087483(), Mode.FRACTAL);
  }
}
