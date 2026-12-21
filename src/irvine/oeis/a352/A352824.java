package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A352824 Number of fixed points y(i) = i, where y is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A352824 extends HeinzWords {

  protected A352824(final boolean fixed) {
    super(p -> {
      int count = 0;
      for (int k = 0; k < p.length; ++k) {
        if ((p[k] == k + 1) == fixed) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }

  /** Construct the sequence. */
  public A352824() {
    this(true);
  }
}
