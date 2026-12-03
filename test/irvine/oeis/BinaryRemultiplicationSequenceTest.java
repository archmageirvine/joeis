package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Validate exact binary remultiplication preimages against small exhaustive ranges.
 * @author Gregory Morse
 */
public class BinaryRemultiplicationSequenceTest extends TestCase {

  private static void check(final boolean upward, final int bound, final Function<Z, Z> map) {
    final int[] count = new int[65];
    final int[] min = new int[65];
    final int[] max = new int[65];
    for (int i = 0; i <= bound; ++i) {
      final Z n = map.apply(Z.valueOf(i));
      if (n.compareTo(Z.valueOf(64)) <= 0) {
        final int index = n.intValueExact();
        if (count[index]++ == 0) {
          min[index] = i;
        }
        max[index] = i;
      }
    }
    final BinaryRemultiplicationSequence countSeq = new BinaryRemultiplicationSequence(upward, BinaryRemultiplicationSequence.Statistic.COUNT);
    final BinaryRemultiplicationSequence minSeq = new BinaryRemultiplicationSequence(upward, BinaryRemultiplicationSequence.Statistic.MINIMUM);
    final BinaryRemultiplicationSequence maxSeq = new BinaryRemultiplicationSequence(upward, BinaryRemultiplicationSequence.Statistic.MAXIMUM);
    for (int k = 0; k < count.length; ++k) {
      assertEquals(count[k], countSeq.next().intValueExact());
      assertEquals(min[k], minSeq.next().intValueExact());
      assertEquals(max[k], maxSeq.next().intValueExact());
    }
  }

  public void testUpwardPreimages() {
    // Every upward preimage is at most its image.
    check(true, 64, BinaryPolynomialTransforms::ordinaryProduct);
  }

  public void testDownwardPreimages() {
    // Degree at most six implies an integer preimage at most 3^6.
    check(false, 729, BinaryPolynomialTransforms::carrylessProduct);
  }
}
