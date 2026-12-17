package irvine.oeis.a106;

import irvine.oeis.OptimalGolombRuler;

/**
 * A106676 Marks on 9-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A106676 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A106676() {
    super(0, 9, 1, 0, true);
  }
}
