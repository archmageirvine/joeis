package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Spanish;

/**
 * A117383 Positive numbers whose Spanish names do not include repeated letters.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A117383 extends FiniteSequence {

  private void test(final int k) {
    final String name = Spanish.SINGLETON.toText(k);
    final long letters = name.chars().filter(Character::isLetter).count();
    if (name.chars().filter(Character::isLetter).distinct().count() == letters) {
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A117383() {
    super(1, FINITE, new Z[0]);
    // "mil" rules out any hundreds component (both use i), and "millon" repeats l.
    for (int k = 1; k < 1000; ++k) {
      test(k);
    }
    for (int k = 1; k < 100; ++k) {
      for (int j = 0; j < 100; ++j) {
        test(k * 1000 + j);
      }
    }
  }
}
