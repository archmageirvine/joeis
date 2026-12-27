package irvine.oeis.a219;

import java.time.DayOfWeek;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A219241 Distribution of letters in the name of the days of the week (English).
 * @author Georg Fischer, Gregory Morse
 */
public class A219241 extends FiniteSequence {

  /** Construct the sequence. */
  public A219241() {
    super(1, FINITE, new Z[0]);
    final int[] counts = new int[26];
    for (final DayOfWeek word : DayOfWeek.values()) {
      for (final char c : word.name().toCharArray()) {
        ++counts[c - 'A'];
      }
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }
}
