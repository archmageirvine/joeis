package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031873 Lexically first 10-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031873 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031873() {
    super(1, 10, 1, 1, false);
  }
}
