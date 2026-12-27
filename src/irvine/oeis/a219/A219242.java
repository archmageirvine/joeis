package irvine.oeis.a219;

import java.time.Month;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A219242 Distribution of letters in the name of all months of the year (English).
 * @author Georg Fischer, Gregory Morse
 */
public class A219242 extends FiniteSequence {

  /** Construct the sequence. */
  public A219242() {
    super(1, FINITE, new Z[0]);
    final int[] counts = new int[26];
    for (final Month word : Month.values()) {
      for (final char c : word.name().toCharArray()) {
        ++counts[c - 'A'];
      }
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }
}
