package irvine.oeis.a094;

import irvine.oeis.PrependSequence;
import irvine.oeis.a109.A109890;

/**
 * A094339 Beginning with 2, least number not occurring earlier that divides the sum of all previous terms.
 * @author Gregory Morse
 */
public class A094339 extends PrependSequence {

  /** Construct the sequence. */
  public A094339() {
    super(1, new A109890().skip(2), 2, 1);
  }
}
