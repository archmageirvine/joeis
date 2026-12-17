package irvine.oeis.a019;

import irvine.oeis.a000.A000217;
import irvine.oeis.games.SubtractionGame;

/**
 * A019509 Nim-values for the impartial game Take-a-Triangle.
 * @author Sean A. Irvine
 */
public class A019509 extends SubtractionGame {

  /** Construct the sequence. */
  public A019509() {
    super(new A000217());
  }
}
