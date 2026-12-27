package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a034.A034139;

/**
 * A125573 a(n) = number of n-digit terms with different sets of decimal digits in A108571.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A125573 extends FiniteSequence {

  /** Construct the sequence. */
  public A125573() {
    super(1, FINITE, new Z[0]);
    // Each chosen digit d contributes d places.
    final A034139 partitions = new A034139();
    partitions.next();
    for (Z n; !(n = partitions.next()).isZero(); ) {
      add(n);
    }
  }
}
