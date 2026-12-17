package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079423 Marks on lexicographically earliest 8-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079423 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079423() {
    super(1, 8, 1, 0, false);
  }
}
