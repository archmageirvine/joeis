package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A174628 "Binary dates": take the dates with the format dd/mm/yy that have only 0's and 1's and transform their value to base 10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174628 extends FiniteSequence {

  protected A174628(final boolean monthFirst) {
    super(1, FINITE, new Z[0]);
    // The valid two-bit day and month fields are 01, 10 and 11.
    for (int y = 0; y <= 3; ++y) {
      for (int m = 1; m <= 3; ++m) {
        for (int d = 1; d <= 3; ++d) {
          add(Z.valueOf((monthFirst ? 16 * m + 4 * d : 16 * d + 4 * m) + y));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A174628() {
    this(false);
  }
}
