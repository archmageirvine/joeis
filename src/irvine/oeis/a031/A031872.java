package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031872 Lexically first 9-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031872 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031872() {
    super(1, 9, 1, 1, false);
  }
}
