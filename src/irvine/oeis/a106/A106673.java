package irvine.oeis.a106;

import irvine.oeis.OptimalGolombRuler;

/**
 * A106673 Marks on lexicographically third 7-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A106673 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A106673() {
    super(0, 7, 3, 0, false);
  }
}
