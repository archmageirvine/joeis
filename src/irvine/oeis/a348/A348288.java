package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A348288 Variation on the Inventory Sequence A342585: the same rules as A342585 are used except that the terms count the occurrences of the iterating number, treated as a string, in the string concatenation of all previous terms. See the Comments.
 * count the occurrences of the iterating number, treated as a string, in the string concatenation of all previous
 * terms. See the Comments.
 * @author Gregory Morse
 */
public class A348288 extends AbstractSequence {

  /** Construct the sequence. */
  public A348288() {
    super(0);
  }

  private final StringBuilder mDigits = new StringBuilder();
  private Z mValue = Z.ZERO;
  @Override
  public Z next() {
    final String pattern = mValue.toString();
    long count = 0;
    for (int k = mDigits.indexOf(pattern); k >= 0; k = mDigits.indexOf(pattern, k + 1)) {
      ++count;
    }
    mDigits.append(count);
    mValue = count == 0 ? Z.ZERO : mValue.add(1);
    return Z.valueOf(count);
  }
}
