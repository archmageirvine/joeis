package irvine.oeis;

import irvine.oeis.a008.A008289;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * Counts partitions into a given number of distinct parts with greatest common divisor 1.
 * @author Gregory Morse
 */
public class PrimitiveDistinctPartition extends MobiusTransformSequence {

  /**
   * Construct the sequence.
   * @param parts number of distinct parts
   */
  protected PrimitiveDistinctPartition(final int parts) {
    this(parts, new A008289());
  }

  private PrimitiveDistinctPartition(final int parts, final A008289 all) {
    // Dividing the parts by their gcd gives a primitive partition.
    super(parts * (parts + 1) / 2, new LambdaSequence(n -> all.a(n, parts)), 1);
    skip(getOffset());
  }
}
