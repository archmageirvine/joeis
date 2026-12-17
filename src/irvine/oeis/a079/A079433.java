package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079433 Marks on lexicographically earliest 12-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079433 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079433() {
    super(1, 12, 1, 0, false);
  }
}
