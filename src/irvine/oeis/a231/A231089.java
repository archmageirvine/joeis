package irvine.oeis.a231;

import irvine.oeis.DivisorSumFilter;

/**
 * A231089 Initial members of abundant quadruplets, i.e., values of k such that (k, k+2, k+4, k+6) are all abundant numbers.
 * @author Gregory Morse
 */
public class A231089 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A231089() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    for (int i = 0; i < 8; i += 2) {
      if (sigma(i) <= 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
