package irvine.oeis.a078;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078136 Numbers having exactly one representation as sum of squares&gt;1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078136 extends FiniteSequence {

  /** Construct the sequence. */
  public A078136() {
    super(1, FINITE, new Z[0]);
    final A078134 seq = new A078134();
    // Four consecutive counts > 1 suffice: appending a 4 preserves distinct partitions.
    int run = 0;
    for (int k = 1; run < 4; ++k) {
      final Z count = seq.next();
      if (Z.ONE.equals(count)) {
        add(Z.valueOf(k));
      }
      run = count.compareTo(Z.ONE) > 0 ? run + 1 : 0;
    }
  }
}
