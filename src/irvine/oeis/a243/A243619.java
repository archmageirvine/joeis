package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243619 Prime numbers n whose digital sum equals the number of bits in its binary expansion.
 * @author Gregory Morse
 */
public class A243619 extends FilterSequence {

  /** Construct the sequence. */
  public A243619() {
    super(1, new A000040(), n ->
      Functions.DIGIT_SUM.z(10, n).equals(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(2, n)))));
  }
}
