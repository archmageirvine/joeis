package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381625 a(n) is the number of occurrences of n in A381624.
 * @author Gregory Morse
 */
public class A381625 extends LambdaSequence {

  private A381625(final A381627 table) {
    super(0, n -> Z.valueOf(table.representations(Math.toIntExact(n)).size()));
  }

  /** Construct the sequence. */
  public A381625() {
    this(new A381627());
  }
}
