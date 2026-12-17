package irvine.oeis.a347;

import irvine.oeis.Combiner;
import irvine.oeis.a339.A339846;

/**
 * A347440 Number of factorizations of n with alternating product &lt; 1.
 * @author Gregory Morse
 */
public class A347440 extends Combiner {

  /** Construct the sequence. */
  public A347440() {
    super(1, new A339846(), new A347438(), SUBTRACT);
  }
}
