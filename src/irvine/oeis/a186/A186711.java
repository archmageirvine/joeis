package irvine.oeis.a186;

import irvine.oeis.Combiner;
import irvine.oeis.a003.A003586;

/**
 * A186711 Greatest common divisor of the n-th and (n+1)st 3-smooth numbers.
 * @author Gregory Morse
 */
public class A186711 extends Combiner {

  /** Construct the sequence. */
  public A186711() {
    super(1, new A003586(), new A003586().skip(1), Combiner.GCD);
  }
}
