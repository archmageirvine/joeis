package irvine.oeis.a014;

import irvine.oeis.a000.A000040;
import irvine.oeis.games.SubtractionGame;

/**
 * A014589 Nim function for Take-a-Prime (or Subtract-a-Prime) Game.
 * @author Sean A. Irvine
 */
public class A014589 extends SubtractionGame {

  /** Construct the sequence. */
  public A014589() {
    super(new A000040());
  }
}
