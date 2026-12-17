package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031869 Lexically first 6-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031869 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031869() {
    super(1, 6, 1, 1, false);
  }
}
