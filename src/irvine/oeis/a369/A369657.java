package irvine.oeis.a369;

import irvine.oeis.Combiner;
import irvine.oeis.a003.A003415;
import irvine.oeis.a356.A356253;

/**
 * A369657 a(n) = A356253(n) - A003415(n).
 * @author Gregory Morse
 */
public class A369657 extends Combiner {

  /** Construct the sequence. */
  public A369657() {
    super(1, new A356253(), new A003415().skip(1), SUBTRACT);
  }
}
