package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Counts the summands in the Zeckendorf representation of each input.
 * @author Gregory Morse
 */
public class ZeckendorfWeightSequence extends SimpleTransformSequence {

  /**
   * Construct the transform.
   * @param sequence sequence of nonnegative inputs
   */
  protected ZeckendorfWeightSequence(final Sequence sequence) {
    super(sequence, ZeckendorfWeightSequence::weight);
  }

  static Z weight(final Z value) {
    Z low = Z.ONE;
    Z high = Z.TWO;
    while (high.compareTo(value) <= 0) {
      final Z next = high.add(low);
      low = high;
      high = next;
    }
    int count = 0;
    Z remaining = value;
    while (!remaining.isZero()) {
      if (remaining.compareTo(low) >= 0) {
        remaining = remaining.subtract(low);
        ++count;
      }
      final Z previous = high.subtract(low);
      high = low;
      low = previous;
    }
    return Z.valueOf(count);
  }
}
