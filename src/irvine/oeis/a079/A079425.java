package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079425 Marks on lexicographically earliest 9-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079425 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079425() {
    super(1, 9, 1, 0, false);
  }
}
