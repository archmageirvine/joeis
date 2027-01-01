package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.a118.A118763;

/**
 * A372407 a(n) = smallest prime not occurring earlier having in decimal representation to its predecessor Levenshtein distance = 1.
 * @author Gregory Morse
 */
public class A372407 extends A118763 {

  /** Construct the sequence. */
  public A372407() {
    super(1, Z.TWO, Z::isProbablePrime);
  }
}
