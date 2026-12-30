package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.a120.A120698;

/**
 * A278985 List of words of length n over an alphabet of size 3 that are in standard order.
 * @author Gregory Morse
 */
public class A278985 extends A120698 {

  private final int mLimit;

  /**
   * Construct the sequence for a given alphabet.
   * @param limit alphabet size
   */
  protected A278985(final int limit) {
    mLimit = limit;
  }

  /** Construct the sequence. */
  public A278985() {
    this(3);
  }

  protected boolean accept(final int[] word) {
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final int[] word = nextWord(mLimit);
      if (accept(word)) {
        final StringBuilder sb = new StringBuilder();
        for (final int d : word) {
          sb.append(d);
        }
        return new Z(sb.toString());
      }
    }
  }
}
