package irvine.oeis.a231;

import irvine.oeis.DivisorSumFilter;

/**
 * A231088 Initial members of abundant triples, i.e., values of k such that (k, k+2, k+4) are all abundant numbers.
 * @author Gregory Morse
 */
public class A231088 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A231088() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    for (int i = 0; i < 6; i += 2) {
      if (sigma(i) <= 2 * (n + i)) {
        return false;
      }
    }
    return true;
  }
}
