package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a119.A119461;

/**
 * A121477 Zeroless palindromes with digit sum 9.
 * @author Georg Fischer, Gregory Morse
 */
public class A121477 extends FiniteSequence {

  /** Construct the sequence. */
  public A121477() {
    super(1, FINITE, new Z[0]);
    final A119461 seq = new A119461(9);
    for (Z k; (k = seq.next()) != null; ) {
      if (Functions.REVERSE.z(k).equals(k)) {
        add(k);
      }
    }
  }
}
