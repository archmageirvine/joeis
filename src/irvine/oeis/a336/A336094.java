package irvine.oeis.a336;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;

/**
 * A336094 Digit of Pi multiplied by the next digit of Pi.
 * @author Gregory Morse
 */
public class A336094 extends Combiner {

  /** Construct the sequence. */
  public A336094() {
    super(1, new A000796(), new A000796().skip(), MULTIPLY);
  }
}
