package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.partition.PartSizePartitionSubsequence;

/**
 * A098642 Number of partitions of Fibonacci(n) into odd Fibonacci numbers.
 * @author Gregory Morse
 */
public class A098642 extends PartSizePartitionSubsequence {
  /** Construct the sequence. */
  public A098642() {
    this(0, true);
  }

  /**
   * Choose the allowed parity of the Fibonacci parts.
   * @param offset sequence offset and first Fibonacci index
   * @param odd whether the parts are odd
   */
  protected A098642(final int offset, final boolean odd) {
    super(offset, new LambdaSequence(offset, n -> Functions.FIBONACCI.z(n)), new Sequence1() {
      private long mIndex = 1; // Start from F(2) to avoid the repeated one.

      @Override
      public Z next() {
        Z part;
        do {
          part = Functions.FIBONACCI.z(++mIndex);
        } while (part.isOdd() != odd);
        return part;
      }
    });
  }
}
