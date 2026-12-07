package irvine.oeis.a193;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a194.A194126;

/**
 * A193042 Natural fractal sequence of A194126.
 * @author Gregory Morse
 */
public class A193042 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A193042() {
    super(1, new A194126(), Mode.FRACTAL);
  }
}
