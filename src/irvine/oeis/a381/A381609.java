package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381609 a(n) is the number of occurrences of n in A381607.
 * @author Gregory Morse
 */
public class A381609 extends LambdaSequence {

  private A381609(final A381610 table) {
    super(0, n -> Z.valueOf(table.representations(Math.toIntExact(n)).size()));
  }

  /** Construct the sequence. */
  public A381609() {
    this(new A381610());
  }
}
