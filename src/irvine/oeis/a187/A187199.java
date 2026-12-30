package irvine.oeis.a187;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000002;

/**
 * A187199 Parse the Kolakoski sequence A000002 into distinct phrases 1, 2, 21, 12, 122, 1221, 121, 12212, 11, ...; a(n) = length of n-th phrase.
 * @author Gregory Morse
 */
public class A187199 extends A000002 {

  private final HashSet<String> mSeen = new HashSet<>();

  @Override
  public Z next() {
    final StringBuilder phrase = new StringBuilder();
    do {
      phrase.append(super.next());
    } while (!mSeen.add(phrase.toString()));
    return Z.valueOf(phrase.length());
  }
}
