package irvine.oeis.a389;

import irvine.oeis.Combiner;

/**
 * A389209
 * @author Gregory Morse
 */
public class A389209 extends Combiner {

  /** Construct the sequence. */
  public A389209() {
    super(1, new A389207(), new A389208(), GCD);
  }
}
