package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.a118.A118763;

/**
 * A372408 a(n) = smallest composite not occurring earlier having in decimal representation to its predecessor Levenshtein distance = 1; a(1)=1.
 * @author Gregory Morse
 */
public class A372408 extends A118763 {

  /** Construct the sequence. */
  public A372408() {
    super(1, Z.ONE, k -> k.compareTo(Z.THREE) > 0 && !k.isProbablePrime());
  }
}
