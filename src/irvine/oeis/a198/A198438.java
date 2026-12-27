package irvine.oeis.a198;

import irvine.oeis.Combiner;

/**
 * A198438 Common differences in triples of squares in arithmetic progression, that are not a multiples of other triples in (A198384, A198385, A198386).
 * @author Gregory Morse
 */
public class A198438 extends Combiner {

  /** Construct the sequence. */
  public A198438() {
    super(1, new A198436(), new A198435(), SUBTRACT);
  }
}
